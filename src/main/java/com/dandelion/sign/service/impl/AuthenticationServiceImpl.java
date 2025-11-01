package com.dandelion.sign.service.impl;

import cn.hutool.core.exceptions.ValidateException;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.authentication.AuthenticationForm;
import com.dandelion.sign.bean.parameterPM.authentication.AuthenticationPageForm;
import com.dandelion.sign.bean.parameterPM.authentication.AuthenticationUpdateForm;
import com.dandelion.sign.bean.tableDO.Authentication;
import com.dandelion.sign.bean.tableDO.Customer;
import com.dandelion.sign.bean.tableVO.AuthenticationVO;
import com.dandelion.sign.mapper.AuthenticationMapper;
import com.dandelion.sign.mapper.CustomerMapper;
import com.dandelion.sign.service.IAuthenticationService;
import lombok.SneakyThrows;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * Authentication服务实现类
 * </p>
 *
 * @author Nathan
 * @since 2023-07-04
 */
@Service
public class AuthenticationServiceImpl extends ServiceImpl<AuthenticationMapper, Authentication> implements IAuthenticationService {
    @Autowired
    private CustomerMapper customerMapper;

    @Override
    public Integer save(AuthenticationForm record) {
        Authentication data = this.convertDO(record);
        data.setCreateTime(new Date());
        return baseMapper.insert(data);
    }

    @Override
    public Integer updateById(AuthenticationUpdateForm record) {
        Authentication data = this.convertDO(record);
        data.setUpdateTime(new Date());
        return baseMapper.updateById(data);
    }

    @SneakyThrows
    @Override
    public Integer deleteById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new ValidateException(ResponseResult.PARAM_EMPTY);
        }
        return baseMapper.deleteById(id);
    }

    @SneakyThrows
    @Override
    public AuthenticationVO selectById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new ValidateException(ResponseResult.PARAM_EMPTY);
        }
        Authentication data = baseMapper.selectById(id);
        if (data == null) {
            return null;
        }
        AuthenticationVO vo = new AuthenticationVO();
        BeanUtils.copyProperties(data, vo);
        return vo;
    }

    @Override
    public List<AuthenticationVO> selectAll(AuthenticationForm record) {
        Authentication data = this.convertDO(record);
        QueryWrapper<Authentication> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        List<Authentication> list = baseMapper.selectList(queryWrapper);
        return this.convert(list);
    }

    @Override
    public IPage<AuthenticationVO> selectPage(AuthenticationPageForm record) {
        // form -> do 转换
        Authentication data = this.convertDO(record);
        // 分页数据设置
        Page<Authentication> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        QueryWrapper<Authentication> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        IPage<Authentication> list = baseMapper.selectPage(page, queryWrapper);
        IPage<AuthenticationVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    public IPage<AuthenticationVO> selectPage(AuthenticationPageForm record, QueryWrapper<Authentication> queryWrapper) {
        // form -> do 转换
        Authentication data = this.convertDO(record);
        // 分页数据设置
        Page<Authentication> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        IPage<Authentication> list = baseMapper.selectPage(page, queryWrapper);
        IPage<AuthenticationVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    public String callBack(String notifyData) {
        if (StringUtils.isBlank(notifyData)) {
            return null;
        }
        //分析数据
        JSONObject jsonObject = JSONObject.parseObject(notifyData);
        String vendorData = null;
        //approved   得到正式认可的
        // resubmission_requested  重新提交_请求
        // declined 拒绝
        // expired 已到期
        // abandoned 弃
        // review 审查
        String status = null;
        //数据库存储
        Authentication authentication = new Authentication();
        authentication.setAuthResult(notifyData);
        //类型 0  1 开始提交 2结束提交 3校验结果
        if (jsonObject.containsKey("verification")) {
            authentication.setType(3);
            if (jsonObject.containsKey("verification")) {
                JSONObject jsonObjectVerification = jsonObject.getJSONObject("verification");
                if (jsonObjectVerification.containsKey("vendorData")) {
                    vendorData = jsonObjectVerification.getString("vendorData");
                }
                if (jsonObjectVerification.containsKey("status")) {
                    status = jsonObjectVerification.getString("status");
                }
            }
        } else {
            if (jsonObject.containsKey("id")) {
                authentication.setVeriffId(jsonObject.getString("id"));
            }
            if (jsonObject.containsKey("attemptId")) {
                authentication.setAddressId(jsonObject.getString("attemptId"));
            }
            if (jsonObject.containsKey("feature")) {
                authentication.setFeature(jsonObject.getString("feature"));
            }
            if (jsonObject.containsKey("action")) {
                authentication.setAction(jsonObject.getString("action"));
            }
            if (jsonObject.containsKey("vendorData")) {
                authentication.setVendorData(jsonObject.getString("vendorData"));
                vendorData = jsonObject.getString("vendorData");
            }
            if (jsonObject.containsKey("code")) {
                authentication.setCode(jsonObject.getString("code"));
                if (Integer.valueOf("7071").equals(jsonObject.getInteger("code"))) {
                    authentication.setType(1);
                } else if (Integer.valueOf("7072").equals(jsonObject.getInteger("code"))) {
                    authentication.setType(2);
                }
            }
        }
        authentication.setCreateTime(new Date());
        baseMapper.insert(authentication);
        if ("approved".equals(status)) {
            //修改用户数据
            QueryWrapper<Customer> queryWrapperCustomer = new QueryWrapper<>();
            queryWrapperCustomer.eq("customer_number", vendorData);
            List<Customer> customers = customerMapper.selectList(queryWrapperCustomer);
            if (null != customers && customers.size() > 0) {
                Customer customer = new Customer();
                customer.setId(customers.get(0).getId());
                customer.setIdentityStatus(1);
                customerMapper.updateById(customer);
            }
        }
        return null;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private Authentication convertDO(AuthenticationPageForm form) {
        Authentication data = new Authentication();
        data.setCustomerNumber(form.getCustomerNumber());
        data.setEmailAddress(form.getEmailAddress());
        data.setAccountAddress(form.getAccountAddress());
        data.setFileCode(form.getFileCode());
        data.setOderCode(form.getOderCode());
        data.setType(form.getType());
        data.setVeriffId(form.getVeriffId());
        data.setAddressId(form.getAddressId());
        data.setFeature(form.getFeature());
        data.setCode(form.getCode());
        data.setAction(form.getAction());
        data.setVendorData(form.getVendorData());
        data.setAuthResult(form.getAuthResult());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private Authentication convertDO(AuthenticationForm form) {
        Authentication data = new Authentication();

        data.setCustomerNumber(form.getCustomerNumber());
        data.setEmailAddress(form.getEmailAddress());
        data.setAccountAddress(form.getAccountAddress());
        data.setFileCode(form.getFileCode());
        data.setOderCode(form.getOderCode());
        data.setType(form.getType());
        data.setVeriffId(form.getVeriffId());
        data.setAddressId(form.getAddressId());
        data.setFeature(form.getFeature());
        data.setCode(form.getCode());
        data.setAction(form.getAction());
        data.setVendorData(form.getVendorData());
        data.setAuthResult(form.getAuthResult());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private Authentication convertDO(AuthenticationUpdateForm form) {
        Authentication data = new Authentication();
        data.setId(form.getId());
        data.setCustomerNumber(form.getCustomerNumber());
        data.setEmailAddress(form.getEmailAddress());
        data.setAccountAddress(form.getAccountAddress());
        data.setFileCode(form.getFileCode());
        data.setOderCode(form.getOderCode());
        data.setType(form.getType());
        data.setVeriffId(form.getVeriffId());
        data.setAddressId(form.getAddressId());
        data.setFeature(form.getFeature());
        data.setCode(form.getCode());
        data.setAction(form.getAction());
        data.setVendorData(form.getVendorData());
        data.setAuthResult(form.getAuthResult());
        return data;
    }

    /**
     * Do -> VO
     *
     * @param list 对象
     * @return VO对象
     */
    private List<AuthenticationVO> convert(List<Authentication> list) {
        List<AuthenticationVO> authenticationList = new ArrayList<>();
        if (CollectionUtils.isEmpty(list)) {
            return authenticationList;
        }
        for (Authentication source : list) {
            AuthenticationVO target = new AuthenticationVO();
            BeanUtils.copyProperties(source, target);
            authenticationList.add(target);
        }
        return authenticationList;
    }
}

package com.dandelion.sign.service.impl;

import cn.hutool.core.exceptions.ValidateException;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.enums.CodeEnum;
import com.dandelion.sign.bean.parameterPM.customerpay.CustomerPayForm;
import com.dandelion.sign.bean.parameterPM.customerpay.CustomerPayPageForm;
import com.dandelion.sign.bean.parameterPM.customerpay.CustomerPayUpdateForm;
import com.dandelion.sign.bean.tableDO.CustomerPay;
import com.dandelion.sign.bean.tableVO.CustomerPayVO;
import com.dandelion.sign.bean.tableVO.CustomerVO;
import com.dandelion.sign.mapper.CustomerPayMapper;
import com.dandelion.sign.service.ICustomerPayService;
import com.dandelion.sign.service.ICustomerService;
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
 * CustomerPay服务实现类
 * </p>
 *
 * @author Nathan
 * @since 2023-05-29
 */
@Service
public class CustomerPayServiceImpl extends ServiceImpl<CustomerPayMapper, CustomerPay> implements ICustomerPayService {
    @Autowired
    private ICustomerService customerService;

    @Override
    public Integer save(CustomerPayForm record) {
        CustomerPay data = this.convertDO(record);
        data.setCreateTime(new Date());
        int insert = baseMapper.insert(data);
        return insert;
    }

    @Override
    public Integer updateById(CustomerPayUpdateForm record) {
        CustomerPay data = this.convertDO(record);
        data.setUpdateTime(new Date());
        return baseMapper.updateById(data);
    }

    @Override
    public Integer updateCustomerNumber(CustomerPayUpdateForm record) {
        CustomerPay data = this.convertDO(record);
        CustomerVO customerVO = customerService.selectCustomerToken();
        data.setCustomerNumber(customerVO.getCustomerNumber());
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
    public CustomerPayVO selectById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new ValidateException(ResponseResult.PARAM_EMPTY);
        }
        CustomerPay data = baseMapper.selectById(id);
        if (data == null) {
            return null;
        }
        CustomerPayVO vo = new CustomerPayVO();
        BeanUtils.copyProperties(data, vo);
        return vo;
    }

    @Override
    public List<CustomerPayVO> selectAll(CustomerPayForm record) {
        CustomerPay data = this.convertDO(record);
        QueryWrapper<CustomerPay> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        List<CustomerPay> list = baseMapper.selectList(queryWrapper);
        return this.convert(list);
    }

    @Override
    public IPage<CustomerPayVO> selectPage(CustomerPayPageForm record) {
        // form -> do 转换
        CustomerPay data = this.convertDO(record);
        // 分页数据设置
        Page<CustomerPay> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        QueryWrapper<CustomerPay> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        IPage<CustomerPay> list = baseMapper.selectPage(page, queryWrapper);
        IPage<CustomerPayVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    public IPage<CustomerPayVO> selectPage(CustomerPayPageForm record, QueryWrapper<CustomerPay> queryWrapper) {
        // form -> do 转换
        CustomerPay data = this.convertDO(record);
        // 分页数据设置
        Page<CustomerPay> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        IPage<CustomerPay> list = baseMapper.selectPage(page, queryWrapper);
        IPage<CustomerPayVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    public List<CustomerPayVO> queryPayStatus() {
        CustomerVO customerVO = customerService.selectCustomerToken();
        QueryWrapper<CustomerPay> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("customer_number", customerVO.getCustomerNumber());
        queryWrapper.eq("pay_status", 2);
        List<CustomerPay> list = baseMapper.selectList(queryWrapper);
        return this.convert(list);
    }




    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private CustomerPay convertDO(CustomerPayPageForm form) {
        CustomerPay data = new CustomerPay();
        data.setCustomerNumber(form.getCustomerNumber());
        data.setContractId(form.getContractId());
        data.setOderNo(form.getOderNo());
        data.setPayStatus(form.getPayStatus());
        data.setRespData(form.getRespData());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private CustomerPay convertDO(CustomerPayForm form) {
        CustomerPay data = new CustomerPay();

        data.setCustomerNumber(form.getCustomerNumber());
        data.setContractId(form.getContractId());
        data.setOderNo(form.getOderNo());
        data.setPayStatus(form.getPayStatus());
        data.setRespData(form.getRespData());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private CustomerPay convertDO(CustomerPayUpdateForm form) {
        CustomerPay data = new CustomerPay();
        data.setId(form.getId());
        data.setCustomerNumber(form.getCustomerNumber());
        data.setContractId(form.getContractId());
        data.setOderNo(form.getOderNo());
        data.setPayStatus(form.getPayStatus());
        data.setRespData(form.getRespData());
        return data;
    }

    /**
     * Do -> VO
     *
     * @param list 对象
     * @return VO对象
     */
    private List<CustomerPayVO> convert(List<CustomerPay> list) {
        List<CustomerPayVO> customerPayList = new ArrayList<>();
        if (CollectionUtils.isEmpty(list)) {
            return customerPayList;
        }
        for (CustomerPay source : list) {
            CustomerPayVO target = new CustomerPayVO();
            BeanUtils.copyProperties(source, target);
            customerPayList.add(target);
        }
        return customerPayList;
    }
}

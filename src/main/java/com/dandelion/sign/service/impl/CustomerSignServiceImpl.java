package com.dandelion.sign.service.impl;

import cn.hutool.core.exceptions.ValidateException;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.customersign.CustomerSignForm;
import com.dandelion.sign.bean.parameterPM.customersign.CustomerSignPageForm;
import com.dandelion.sign.bean.parameterPM.customersign.CustomerSignUpdateForm;
import com.dandelion.sign.bean.tableDO.CustomerContract;
import com.dandelion.sign.bean.tableDO.CustomerSign;
import com.dandelion.sign.bean.tableVO.CustomerSignVO;
import com.dandelion.sign.bean.tableVO.CustomerVO;
import com.dandelion.sign.mapper.CustomerContractMapper;
import com.dandelion.sign.mapper.CustomerSignMapper;
import com.dandelion.sign.service.ICustomerService;
import com.dandelion.sign.service.ICustomerSignService;
import com.dandelion.sign.webApi.bean.PM.CustomerContractPageSignWebForm;
import com.dandelion.sign.webApi.bean.VO.ContractWebVO;
import lombok.SneakyThrows;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * CustomerSign服务实现类
 * </p>
 *
 * @author Nathan
 * @since 2023-04-19
 */
@Service
public class CustomerSignServiceImpl extends ServiceImpl<CustomerSignMapper, CustomerSign> implements ICustomerSignService {
    @Autowired
    private ICustomerService customerService;
    @Autowired
    private CustomerContractMapper customerContractMapper;

    @Override
    public Integer save(CustomerSignForm record) {
        CustomerSign data = this.convertDO(record);
        data.setCreateTime(new Date());
        return baseMapper.insert(data);
    }

    @Override
    public Integer updateById(CustomerSignUpdateForm record) {
        CustomerSign data = this.convertDO(record);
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
    public CustomerSignVO selectById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new ValidateException(ResponseResult.PARAM_EMPTY);
        }
        CustomerSign data = baseMapper.selectById(id);
        if (data == null) {
            return null;
        }
        CustomerSignVO vo = new CustomerSignVO();
        BeanUtils.copyProperties(data, vo);
        return vo;
    }

    @Override
    public List<CustomerSignVO> selectAll(CustomerSignForm record) {
        CustomerSign data = this.convertDO(record);
        QueryWrapper<CustomerSign> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        List<CustomerSign> list = baseMapper.selectList(queryWrapper);
        return this.convert(list);
    }

    @Override
    public IPage<CustomerSignVO> selectPage(CustomerSignPageForm record) {
        // form -> do 转换
        CustomerSign data = this.convertDO(record);
        // 分页数据设置
        Page<CustomerSign> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        QueryWrapper<CustomerSign> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        IPage<CustomerSign> list = baseMapper.selectPage(page, queryWrapper);
        IPage<CustomerSignVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    public IPage<CustomerSignVO> selectPage(CustomerSignPageForm record, QueryWrapper<CustomerSign> queryWrapper) {
        // form -> do 转换
        CustomerSign data = this.convertDO(record);
        // 分页数据设置
        Page<CustomerSign> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        IPage<CustomerSign> list = baseMapper.selectPage(page, queryWrapper);
        IPage<CustomerSignVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    public IPage<ContractWebVO> selectPageForWeb(CustomerContractPageSignWebForm param) {
        CustomerVO customerVO = customerService.selectCustomerToken();

        Page<CustomerSign> page = new Page<>(param.getCurrent(), param.getSize());
        QueryWrapper<CustomerSign> queryWrapperCustomerSign = new QueryWrapper<>();
        queryWrapperCustomerSign.eq("customer_number", customerVO.getCustomerNumber());
        if (StringUtils.isNotBlank(param.getFileName())) {
            queryWrapperCustomerSign.like("file_name", param.getFileName());
        }
        if (Objects.nonNull(param.getStatus())) {
            queryWrapperCustomerSign.eq("status", customerVO.getStatus());
        }
        queryWrapperCustomerSign.orderByDesc("create_time");
        IPage<CustomerSign> list = baseMapper.selectPage(page, queryWrapperCustomerSign);

        IPage<ContractWebVO> iPage = new Page<>();
        List<ContractWebVO> convert = this.convertContractVO(list.getRecords());
        for (ContractWebVO customerContractVO : convert) {
            customerContractVO.setIdentityStatus(customerVO.getIdentityStatus());
        }
        iPage.setRecords(convert);
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }
    private List<ContractWebVO> convertContractVO(List<CustomerSign> list) {
        List<ContractWebVO> customerContractList = new ArrayList<>();
        if (CollectionUtils.isEmpty(list)) {
            return customerContractList;
        }
        for (CustomerSign source : list) {
            ContractWebVO target = new ContractWebVO();
            BeanUtils.copyProperties(source, target);
            //签署状态0未签署 1已签署
            target.setStatus(source.getSignState());
            //查询位置信息
            String fileCode = source.getFileCode();
            QueryWrapper<CustomerContract> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("file_code", fileCode);
            List<CustomerContract> listCustomerContract = customerContractMapper.selectList(queryWrapper);
            if (null != listCustomerContract && listCustomerContract.size() > 0) {
                String placeMark = listCustomerContract.get(0).getPlaceMark();
                target.setPlaceMark(placeMark);
                target.setAuthentication(listCustomerContract.get(0).getAuthentication());
            }
            customerContractList.add(target);
        }
        return customerContractList;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private CustomerSign convertDO(CustomerSignPageForm form) {
        CustomerSign data = new CustomerSign();
        data.setCustomerNumber(form.getCustomerNumber());
        data.setFileCode(form.getFileCode());
        data.setFileName(form.getFileName());
        data.setSignState(form.getSignState());
        data.setSignTime(form.getSignTime());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private CustomerSign convertDO(CustomerSignForm form) {
        CustomerSign data = new CustomerSign();

        data.setCustomerNumber(form.getCustomerNumber());
        data.setFileCode(form.getFileCode());
        data.setFileName(form.getFileName());
        data.setSignState(form.getSignState());
        data.setSignTime(form.getSignTime());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private CustomerSign convertDO(CustomerSignUpdateForm form) {
        CustomerSign data = new CustomerSign();
        data.setId(form.getId());
        data.setCustomerNumber(form.getCustomerNumber());
        data.setFileCode(form.getFileCode());
        data.setFileName(form.getFileName());
        data.setSignState(form.getSignState());
        data.setSignTime(form.getSignTime());
        return data;
    }

    /**
     * Do -> VO
     *
     * @param list 对象
     * @return VO对象
     */
    private List<CustomerSignVO> convert(List<CustomerSign> list) {
        List<CustomerSignVO> customerSignList = new ArrayList<>();
        if (CollectionUtils.isEmpty(list)) {
            return customerSignList;
        }
        for (CustomerSign source : list) {
            CustomerSignVO target = new CustomerSignVO();
            BeanUtils.copyProperties(source, target);
            customerSignList.add(target);
        }
        return customerSignList;
    }


}

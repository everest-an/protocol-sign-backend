package com.dandelion.sign.service.impl;

import cn.hutool.core.exceptions.ValidateException;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.contracthistory.ContractHistoryForm;
import com.dandelion.sign.bean.parameterPM.contracthistory.ContractHistoryPageForm;
import com.dandelion.sign.bean.parameterPM.contracthistory.ContractHistoryUpdateForm;
import com.dandelion.sign.bean.tableDO.ContractHistory;
import com.dandelion.sign.bean.tableVO.ContractHistoryVO;
import com.dandelion.sign.mapper.ContractHistoryMapper;
import com.dandelion.sign.service.IContractHistoryService;
import lombok.SneakyThrows;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * ContractHistory服务实现类
 * </p>
 *
 * @author Nathan
 * @since 2023-04-19
 */
@Service
public class ContractHistoryServiceImpl extends ServiceImpl<ContractHistoryMapper, ContractHistory> implements IContractHistoryService {
    @Override
    public Integer save(ContractHistoryForm record) {
        ContractHistory data = this.convertDO(record);
        data.setCreateTime(new Date());
        return baseMapper.insert(data);
    }

    @Override
    public Integer updateById(ContractHistoryUpdateForm record) {
        ContractHistory data = this.convertDO(record);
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
    public ContractHistoryVO selectById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new ValidateException(ResponseResult.PARAM_EMPTY);
        }
        ContractHistory data = baseMapper.selectById(id);
        if (data == null) {
            return null;
        }
        ContractHistoryVO vo = new ContractHistoryVO();
        BeanUtils.copyProperties(data, vo);
        return vo;
    }

    @Override
    public List<ContractHistoryVO> selectAll(ContractHistoryForm record) {
        ContractHistory data = this.convertDO(record);
        QueryWrapper<ContractHistory> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        List<ContractHistory> list = baseMapper.selectList(queryWrapper);
        return this.convert(list);
    }

    @Override
    public IPage<ContractHistoryVO> selectPage(ContractHistoryPageForm record) {
        // form -> do 转换
        ContractHistory data = this.convertDO(record);
        // 分页数据设置
        Page<ContractHistory> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        QueryWrapper<ContractHistory> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        IPage<ContractHistory> list = baseMapper.selectPage(page, queryWrapper);
        IPage<ContractHistoryVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    public IPage<ContractHistoryVO> selectPage(ContractHistoryPageForm record, QueryWrapper<ContractHistory> queryWrapper) {
        // form -> do 转换
        ContractHistory data = this.convertDO(record);
        // 分页数据设置
        Page<ContractHistory> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        IPage<ContractHistory> list = baseMapper.selectPage(page, queryWrapper);
        IPage<ContractHistoryVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }


    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private ContractHistory convertDO(ContractHistoryPageForm form) {
        ContractHistory data = new ContractHistory();
        data.setCustomerNumber(form.getCustomerNumber());
        data.setItemId(form.getItemId());
        data.setUrl(form.getUrl());
        data.setBase64(form.getBase64());
        data.setFileCode(form.getFileCode());
        data.setFileCodeNew(form.getFileCodeNew());
        data.setRemark(form.getRemark());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private ContractHistory convertDO(ContractHistoryForm form) {
        ContractHistory data = new ContractHistory();
        data.setCustomerNumber(form.getCustomerNumber());
        data.setItemId(form.getItemId());
        data.setUrl(form.getUrl());
        data.setBase64(form.getBase64());
        data.setFileCode(form.getFileCode());
        data.setFileCodeNew(form.getFileCodeNew());
        data.setRemark(form.getRemark());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private ContractHistory convertDO(ContractHistoryUpdateForm form) {
        ContractHistory data = new ContractHistory();
        data.setCustomerNumber(form.getCustomerNumber());
        data.setId(form.getId());
        data.setItemId(form.getItemId());
        data.setUrl(form.getUrl());
        data.setBase64(form.getBase64());
        data.setFileCode(form.getFileCode());
        data.setFileCodeNew(form.getFileCodeNew());
        data.setRemark(form.getRemark());
        return data;
    }

    /**
     * Do -> VO
     *
     * @param list 对象
     * @return VO对象
     */
    private List<ContractHistoryVO> convert(List<ContractHistory> list) {
        List<ContractHistoryVO> contractHistoryList = new ArrayList<>();
        if (CollectionUtils.isEmpty(list)) {
            return contractHistoryList;
        }
        for (ContractHistory source : list) {
            ContractHistoryVO target = new ContractHistoryVO();
            BeanUtils.copyProperties(source, target);
            contractHistoryList.add(target);
        }
        return contractHistoryList;
    }
}

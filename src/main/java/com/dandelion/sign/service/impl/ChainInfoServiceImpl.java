package com.dandelion.sign.service.impl;

import cn.hutool.core.exceptions.ValidateException;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.chaininfo.ChainInfoForm;
import com.dandelion.sign.bean.parameterPM.chaininfo.ChainInfoPageForm;
import com.dandelion.sign.bean.parameterPM.chaininfo.ChainInfoUpdateForm;
import com.dandelion.sign.bean.tableDO.ChainInfo;
import com.dandelion.sign.bean.tableVO.ChainInfoVO;
import com.dandelion.sign.mapper.ChainInfoMapper;
import com.dandelion.sign.service.IChainInfoService;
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
 * ChainInfo服务实现类
 * </p>
 *
 * @author Nathan
 * @since 2023-04-18
 */
@Service
public class ChainInfoServiceImpl extends ServiceImpl<ChainInfoMapper, ChainInfo> implements IChainInfoService {
    @Override
    public Integer save(ChainInfoForm record) {
        ChainInfo data = this.convertDO(record);
        data.setCreateTime(new Date());
        return baseMapper.insert(data);
    }

    @Override
    public Integer updateById(ChainInfoUpdateForm record) {
        ChainInfo data = this.convertDO(record);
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
    public ChainInfoVO selectById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new ValidateException(ResponseResult.PARAM_EMPTY);
        }
        ChainInfo data = baseMapper.selectById(id);
        if (data == null) {
            return null;
        }
        ChainInfoVO vo = new ChainInfoVO();
        BeanUtils.copyProperties(data, vo);
        return vo;
    }

    @Override
    public List<ChainInfoVO> selectAll(ChainInfoForm record) {
        ChainInfo data = this.convertDO(record);
        QueryWrapper<ChainInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        List<ChainInfo> list = baseMapper.selectList(queryWrapper);
        return this.convert(list);
    }

    @Override
    public IPage<ChainInfoVO> selectPage(ChainInfoPageForm record) {
        // form -> do 转换
        ChainInfo data = this.convertDO(record);
        // 分页数据设置
        Page<ChainInfo> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        QueryWrapper<ChainInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        IPage<ChainInfo> list = baseMapper.selectPage(page, queryWrapper);
        IPage<ChainInfoVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    public IPage<ChainInfoVO> selectPage(ChainInfoPageForm record, QueryWrapper<ChainInfo> queryWrapper) {
        // form -> do 转换
        ChainInfo data = this.convertDO(record);
        // 分页数据设置
        Page<ChainInfo> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        IPage<ChainInfo> list = baseMapper.selectPage(page, queryWrapper);
        IPage<ChainInfoVO> iPage = new Page<>();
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
    private ChainInfo convertDO(ChainInfoPageForm form) {
        ChainInfo data = new ChainInfo();
        data.setCustomerNumber(form.getCustomerNumber());
        data.setAccountAddress(form.getAccountAddress());
        data.setPrivateKey(form.getPrivateKey());
        data.setPublicKey(form.getPublicKey());
        data.setMnemonic(form.getMnemonic());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private ChainInfo convertDO(ChainInfoForm form) {
        ChainInfo data = new ChainInfo();

        data.setCustomerNumber(form.getCustomerNumber());
        data.setAccountAddress(form.getAccountAddress());
        data.setPrivateKey(form.getPrivateKey());
        data.setPublicKey(form.getPublicKey());
        data.setMnemonic(form.getMnemonic());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private ChainInfo convertDO(ChainInfoUpdateForm form) {
        ChainInfo data = new ChainInfo();
        data.setId(form.getId());
        data.setCustomerNumber(form.getCustomerNumber());
        data.setAccountAddress(form.getAccountAddress());
        data.setPrivateKey(form.getPrivateKey());
        data.setPublicKey(form.getPublicKey());
        data.setMnemonic(form.getMnemonic());
        return data;
    }

    /**
     * Do -> VO
     *
     * @param list 对象
     * @return VO对象
     */
    private List<ChainInfoVO> convert(List<ChainInfo> list) {
        List<ChainInfoVO> chainInfoList = new ArrayList<>();
        if (CollectionUtils.isEmpty(list)) {
            return chainInfoList;
        }
        for (ChainInfo source : list) {
            ChainInfoVO target = new ChainInfoVO();
            BeanUtils.copyProperties(source, target);
            chainInfoList.add(target);
        }
        return chainInfoList;
    }
}

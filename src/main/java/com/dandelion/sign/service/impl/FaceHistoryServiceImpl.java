package com.dandelion.sign.service.impl;

import com.dandelion.sign.bean.tableDO.FaceHistory;
import com.dandelion.sign.bean.parameterPM.facehistory.FaceHistoryForm;
import com.dandelion.sign.bean.parameterPM.facehistory.FaceHistoryPageForm;
import com.dandelion.sign.bean.parameterPM.facehistory.FaceHistoryUpdateForm;
import com.dandelion.sign.bean.tableVO.FaceHistoryVO;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.mapper.FaceHistoryMapper;
import com.dandelion.sign.service.IFaceHistoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.SneakyThrows;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.util.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import cn.hutool.core.exceptions.ValidateException;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;

/**
 * <p>
 * FaceHistory服务实现类
 * </p>
 *
 * @author Nathan
 * @since 2023-06-16
 */
@Service
public class FaceHistoryServiceImpl extends ServiceImpl<FaceHistoryMapper, FaceHistory> implements IFaceHistoryService {
    @Override
    public Integer save(FaceHistoryForm record) {
        FaceHistory data = this.convertDO(record);
        data.setCreateTime(new Date());
        return baseMapper.insert(data);
    }

    @Override
    public Integer updateById(FaceHistoryUpdateForm record) {
        FaceHistory data = this.convertDO(record);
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
    public FaceHistoryVO selectById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new ValidateException(ResponseResult.PARAM_EMPTY);
        }
        FaceHistory data = baseMapper.selectById(id);
        if (data == null) {
            return null;
        }
        FaceHistoryVO vo = new FaceHistoryVO();
        BeanUtils.copyProperties(data, vo);
        return vo;
    }

    @Override
    public List<FaceHistoryVO> selectAll(FaceHistoryForm record) {
        FaceHistory data = this.convertDO(record);
        QueryWrapper<FaceHistory> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        List<FaceHistory> list = baseMapper.selectList(queryWrapper);
        return this.convert(list);
    }

    @Override
    public IPage<FaceHistoryVO> selectPage(FaceHistoryPageForm record) {
        // form -> do 转换
        FaceHistory data = this.convertDO(record);
        // 分页数据设置
        Page<FaceHistory> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        QueryWrapper<FaceHistory> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        IPage<FaceHistory> list = baseMapper.selectPage(page, queryWrapper);
        IPage<FaceHistoryVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    public IPage<FaceHistoryVO> selectPage(FaceHistoryPageForm record, QueryWrapper<FaceHistory> queryWrapper) {
        // form -> do 转换
        FaceHistory data = this.convertDO(record);
        // 分页数据设置
        Page<FaceHistory> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        IPage<FaceHistory> list = baseMapper.selectPage(page, queryWrapper);
        IPage<FaceHistoryVO> iPage = new Page<>();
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
    private FaceHistory convertDO(FaceHistoryPageForm form) {
        FaceHistory data = new FaceHistory();
        data.setCustomerNumber(form.getCustomerNumber());
        data.setSubmissionId(form.getSubmissionId());
        data.setFaceImage(form.getFaceImage());
        data.setName(form.getName());
        data.setDateOfBirth(form.getDateOfBirth());
        data.setKycStatus(form.getKycStatus());
        data.setFaceSimilarityScore(form.getFaceSimilarityScore());
        data.setLivenessScore(form.getLivenessScore());
        data.setVerificationResult(form.getVerificationResult());
        data.setRetryCount(form.getRetryCount());
        data.setRetry(form.getRetry());
        data.setRemark(form.getRemark());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private FaceHistory convertDO(FaceHistoryForm form) {
        FaceHistory data = new FaceHistory();

        data.setCustomerNumber(form.getCustomerNumber());
        data.setSubmissionId(form.getSubmissionId());
        data.setFaceImage(form.getFaceImage());
        data.setName(form.getName());
        data.setDateOfBirth(form.getDateOfBirth());
        data.setKycStatus(form.getKycStatus());
        data.setFaceSimilarityScore(form.getFaceSimilarityScore());
        data.setLivenessScore(form.getLivenessScore());
        data.setVerificationResult(form.getVerificationResult());
        data.setRetryCount(form.getRetryCount());
        data.setRetry(form.getRetry());
        data.setRemark(form.getRemark());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private FaceHistory convertDO(FaceHistoryUpdateForm form) {
        FaceHistory data = new FaceHistory();
        data.setId(form.getId());
        data.setCustomerNumber(form.getCustomerNumber());
        data.setSubmissionId(form.getSubmissionId());
        data.setFaceImage(form.getFaceImage());
        data.setName(form.getName());
        data.setDateOfBirth(form.getDateOfBirth());
        data.setKycStatus(form.getKycStatus());
        data.setFaceSimilarityScore(form.getFaceSimilarityScore());
        data.setLivenessScore(form.getLivenessScore());
        data.setVerificationResult(form.getVerificationResult());
        data.setRetryCount(form.getRetryCount());
        data.setRetry(form.getRetry());
        data.setRemark(form.getRemark());
        return data;
    }

    /**
     * Do -> VO
     *
     * @param list 对象
     * @return VO对象
     */
    private List<FaceHistoryVO> convert(List<FaceHistory> list) {
        List<FaceHistoryVO> faceHistoryList = new ArrayList<>();
        if (CollectionUtils.isEmpty(list)) {
            return faceHistoryList;
        }
        for (FaceHistory source : list) {
            FaceHistoryVO target = new FaceHistoryVO();
            BeanUtils.copyProperties(source, target);
            faceHistoryList.add(target);
        }
        return faceHistoryList;
    }
}

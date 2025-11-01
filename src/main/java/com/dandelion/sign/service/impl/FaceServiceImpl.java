package com.dandelion.sign.service.impl;

import cn.hutool.core.exceptions.ValidateException;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.face.FaceAddForm;
import com.dandelion.sign.bean.parameterPM.face.FaceForm;
import com.dandelion.sign.bean.parameterPM.face.FacePageForm;
import com.dandelion.sign.bean.parameterPM.face.FaceUpdateForm;
import com.dandelion.sign.bean.tableDO.Face;
import com.dandelion.sign.bean.tableVO.FaceVO;
import com.dandelion.sign.mapper.FaceMapper;
import com.dandelion.sign.service.IFaceService;
import com.dandelion.sign.utils.HttpFileUtils;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * Face服务实现类
 * </p>
 *
 * @author Nathan
 * @since 2023-06-16
 */
@Service
@Slf4j
public class FaceServiceImpl extends ServiceImpl<FaceMapper, Face> implements IFaceService {
    @Override
    public Integer save(FaceForm record) {
        Face data = this.convertDO(record);
        data.setCreateTime(new Date());
        return baseMapper.insert(data);
    }

    @Override
    public ResponseResult faceAdd(FaceAddForm param, MultipartFile idImage) throws Exception {

         //转化为file文件
        // File newFile = new File("");
        // FileOutputStream os = new FileOutputStream(newFile);
        // os.write(idImage.getBytes());
        // os.close();
        // idImage.transferTo(newFile);
        String strUrlPath = "https://rest-api.argoskyc.com/v3/submission/step1";
        HashMap<String, String> params = new HashMap<>();
        params.put("issuingCountry", param.getIssuingCountry());
        params.put("email", param.getEmail());
        params.put("idType", param.getIdType());
        // params.put("issuingCountry", "CHN1");
        // params.put("email", "wjkcool@gmail.com");
        // params.put("idType", "passport");

        // HashMap<String, String> header = new HashMap<>();
        // header.put("x-api-key", "jsOoheVIjb2Xihn3Utk87gNH48E0NMb1nXr2Wkyj");
        // HashMap<String, String> files = new HashMap<>();
        // files.put("idImage", "C:/Users/Admin/Pictures/220ca99f3f57a4bf67cb9f523bb14b3.jpg");
        // String postResult = HttpUtils.sendPostFile(strUrlPath, header, params, files);

        // Map<String, File> FileMap = new HashMap<>();
        // File file = new File("/home/8132/220ca99f3f57a4bf67cb9f523bb14b3.jpg");
        // FileMap.put("idImage", file);
        // System.setProperty("http.proxyHost", "127.0.0.1");
        // System.setProperty("https.proxyHost", "127.0.0.1");
        // System.setProperty("http.proxyPort", "8888");
        // System.setProperty("https.proxyPort", "8888");

        // String postResult = HttpFileUtils.sendRequest(strUrlPath, params, FileMap);
        String postResult = HttpFileUtils.sendRequest4(idImage);
        JSONObject jsonObjectErrcode = JSONObject.parseObject(postResult);
        log.info("上传证件识别内容{}", jsonObjectErrcode);
        if (jsonObjectErrcode.containsKey("code")) {

        }
        ResponseResult<Object> objectResponseResult = new ResponseResult<>();
        objectResponseResult.setResults(jsonObjectErrcode);
        return objectResponseResult;
    }

    @Override
    public Integer updateById(FaceUpdateForm record) {
        Face data = this.convertDO(record);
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
    public FaceVO selectById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new ValidateException(ResponseResult.PARAM_EMPTY);
        }
        Face data = baseMapper.selectById(id);
        if (data == null) {
            return null;
        }
        FaceVO vo = new FaceVO();
        BeanUtils.copyProperties(data, vo);
        return vo;
    }

    @Override
    public List<FaceVO> selectAll(FaceForm record) {
        Face data = this.convertDO(record);
        QueryWrapper<Face> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        List<Face> list = baseMapper.selectList(queryWrapper);
        return this.convert(list);
    }

    @Override
    public IPage<FaceVO> selectPage(FacePageForm record) {
        // form -> do 转换
        Face data = this.convertDO(record);
        // 分页数据设置
        Page<Face> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        QueryWrapper<Face> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        IPage<Face> list = baseMapper.selectPage(page, queryWrapper);
        IPage<FaceVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    public IPage<FaceVO> selectPage(FacePageForm record, QueryWrapper<Face> queryWrapper) {
        // form -> do 转换
        Face data = this.convertDO(record);
        // 分页数据设置
        Page<Face> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        IPage<Face> list = baseMapper.selectPage(page, queryWrapper);
        IPage<FaceVO> iPage = new Page<>();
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
    private Face convertDO(FacePageForm form) {
        Face data = new Face();
        data.setCustomerNumber(form.getCustomerNumber());
        data.setIssuingCountry(form.getIssuingCountry());
        data.setEmail(form.getEmail());
        data.setIdType(form.getIdType());
        data.setIdImage(form.getIdImage());
        data.setIdBackImage(form.getIdBackImage());
        data.setSubmissionId(form.getSubmissionId());
        data.setSubmissionId2(form.getSubmissionId2());
        data.setUserid(form.getUserid());
        data.setCf1(form.getCf1());
        data.setCf2(form.getCf2());
        data.setCf3(form.getCf3());
        data.setReviewOcrData(form.getReviewOcrData());
        data.setDocumentFields(form.getDocumentFields());
        data.setMissingFields(form.getMissingFields());
        data.setFileUpload(form.getFileUpload());
        data.setFileBackUpload(form.getFileBackUpload());
        data.setAcceptedFullIdInfo(form.getAcceptedFullIdInfo());
        data.setRetry(form.getRetry());
        data.setRetryCount(form.getRetryCount());
        data.setKycStatus(form.getKycStatus());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private Face convertDO(FaceForm form) {
        Face data = new Face();

        data.setCustomerNumber(form.getCustomerNumber());
        data.setIssuingCountry(form.getIssuingCountry());
        data.setEmail(form.getEmail());
        data.setIdType(form.getIdType());
        data.setIdImage(form.getIdImage());
        data.setIdBackImage(form.getIdBackImage());
        data.setSubmissionId(form.getSubmissionId());
        data.setSubmissionId2(form.getSubmissionId2());
        data.setUserid(form.getUserid());
        data.setCf1(form.getCf1());
        data.setCf2(form.getCf2());
        data.setCf3(form.getCf3());
        data.setReviewOcrData(form.getReviewOcrData());
        data.setDocumentFields(form.getDocumentFields());
        data.setMissingFields(form.getMissingFields());
        data.setFileUpload(form.getFileUpload());
        data.setFileBackUpload(form.getFileBackUpload());
        data.setAcceptedFullIdInfo(form.getAcceptedFullIdInfo());
        data.setRetry(form.getRetry());
        data.setRetryCount(form.getRetryCount());
        data.setKycStatus(form.getKycStatus());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private Face convertDO(FaceUpdateForm form) {
        Face data = new Face();
        data.setId(form.getId());
        data.setCustomerNumber(form.getCustomerNumber());
        data.setIssuingCountry(form.getIssuingCountry());
        data.setEmail(form.getEmail());
        data.setIdType(form.getIdType());
        data.setIdImage(form.getIdImage());
        data.setIdBackImage(form.getIdBackImage());
        data.setSubmissionId(form.getSubmissionId());
        data.setSubmissionId2(form.getSubmissionId2());
        data.setUserid(form.getUserid());
        data.setCf1(form.getCf1());
        data.setCf2(form.getCf2());
        data.setCf3(form.getCf3());
        data.setReviewOcrData(form.getReviewOcrData());
        data.setDocumentFields(form.getDocumentFields());
        data.setMissingFields(form.getMissingFields());
        data.setFileUpload(form.getFileUpload());
        data.setFileBackUpload(form.getFileBackUpload());
        data.setAcceptedFullIdInfo(form.getAcceptedFullIdInfo());
        data.setRetry(form.getRetry());
        data.setRetryCount(form.getRetryCount());
        data.setKycStatus(form.getKycStatus());
        return data;
    }

    /**
     * Do -> VO
     *
     * @param list 对象
     * @return VO对象
     */
    private List<FaceVO> convert(List<Face> list) {
        List<FaceVO> faceList = new ArrayList<>();
        if (CollectionUtils.isEmpty(list)) {
            return faceList;
        }
        for (Face source : list) {
            FaceVO target = new FaceVO();
            BeanUtils.copyProperties(source, target);
            faceList.add(target);
        }
        return faceList;
    }
}

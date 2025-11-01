package com.dandelion.sign.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.face.FaceAddForm;
import com.dandelion.sign.bean.parameterPM.face.FaceForm;
import com.dandelion.sign.bean.parameterPM.face.FacePageForm;
import com.dandelion.sign.bean.parameterPM.face.FaceUpdateForm;
import com.dandelion.sign.bean.tableDO.Face;
import com.dandelion.sign.bean.tableVO.FaceVO;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

/**
 * <p>
 * Face服务类
 * </p>
 *
 * @author Nathan
 * @since 2023-06-16
 */
public interface IFaceService extends IService<Face> {
    /**
     * 保存信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer save(FaceForm record);

    /**
     * 根据主键更新信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer updateById(FaceUpdateForm record);

    /**
     * 根据主键删除信息对象
     * 逻辑删除,字段改为删除态
     *
     * @param id 主键
     * @return 影响记录数
     */
    Integer deleteById(String id);

    /**
     * 根据主键查询信息对象
     *
     * @param id 主键
     * @return 信息对象
     */
    FaceVO selectById(String id);

    /**
     * 根据主键查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    List<FaceVO> selectAll(FaceForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<FaceVO> selectPage(FacePageForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<FaceVO> selectPage(FacePageForm record, QueryWrapper<Face> wrapper);

    ResponseResult faceAdd(FaceAddForm param, MultipartFile idImage) throws Exception;
}

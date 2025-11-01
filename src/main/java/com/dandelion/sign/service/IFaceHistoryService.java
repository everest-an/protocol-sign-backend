package com.dandelion.sign.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dandelion.sign.bean.parameterPM.facehistory.FaceHistoryForm;
import com.dandelion.sign.bean.parameterPM.facehistory.FaceHistoryPageForm;
import com.dandelion.sign.bean.parameterPM.facehistory.FaceHistoryUpdateForm;
import com.dandelion.sign.bean.tableDO.FaceHistory;
import com.dandelion.sign.bean.tableVO.FaceHistoryVO;

import java.util.List;

/**
 * <p>
 * FaceHistory服务类
 * </p>
 *
 * @author Nathan
 * @since 2023-06-16
 */
public interface IFaceHistoryService extends IService<FaceHistory> {
    /**
     * 保存信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer save(FaceHistoryForm record);

    /**
     * 根据主键更新信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer updateById(FaceHistoryUpdateForm record);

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
    FaceHistoryVO selectById(String id);

    /**
     * 根据主键查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    List<FaceHistoryVO> selectAll(FaceHistoryForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<FaceHistoryVO> selectPage(FaceHistoryPageForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<FaceHistoryVO> selectPage(FaceHistoryPageForm record, QueryWrapper<FaceHistory> wrapper);
}

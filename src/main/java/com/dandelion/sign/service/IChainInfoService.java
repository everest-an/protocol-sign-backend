package com.dandelion.sign.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dandelion.sign.bean.parameterPM.chaininfo.ChainInfoForm;
import com.dandelion.sign.bean.parameterPM.chaininfo.ChainInfoPageForm;
import com.dandelion.sign.bean.parameterPM.chaininfo.ChainInfoUpdateForm;
import com.dandelion.sign.bean.tableDO.ChainInfo;
import com.dandelion.sign.bean.tableVO.ChainInfoVO;

import java.util.List;

/**
 * <p>
 * ChainInfo服务类
 * </p>
 *
 * @author Nathan
 * @since 2023-04-18
 */
public interface IChainInfoService extends IService<ChainInfo> {
    /**
     * 保存信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer save(ChainInfoForm record);

    /**
     * 根据主键更新信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer updateById(ChainInfoUpdateForm record);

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
    ChainInfoVO selectById(String id);

    /**
     * 根据主键查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    List<ChainInfoVO> selectAll(ChainInfoForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<ChainInfoVO> selectPage(ChainInfoPageForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<ChainInfoVO> selectPage(ChainInfoPageForm record, QueryWrapper<ChainInfo> wrapper);
}

package com.dandelion.sign.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dandelion.sign.bean.parameterPM.contracthistory.ContractHistoryForm;
import com.dandelion.sign.bean.parameterPM.contracthistory.ContractHistoryPageForm;
import com.dandelion.sign.bean.parameterPM.contracthistory.ContractHistoryUpdateForm;
import com.dandelion.sign.bean.tableDO.ContractHistory;
import com.dandelion.sign.bean.tableVO.ContractHistoryVO;

import java.util.List;

/**
 * <p>
 * ContractHistory服务类
 * </p>
 *
 * @author Nathan
 * @since 2023-04-19
 */
public interface IContractHistoryService extends IService<ContractHistory> {
    /**
     * 保存信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer save(ContractHistoryForm record);

    /**
     * 根据主键更新信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer updateById(ContractHistoryUpdateForm record);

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
    ContractHistoryVO selectById(String id);

    /**
     * 根据主键查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    List<ContractHistoryVO> selectAll(ContractHistoryForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<ContractHistoryVO> selectPage(ContractHistoryPageForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<ContractHistoryVO> selectPage(ContractHistoryPageForm record, QueryWrapper<ContractHistory> wrapper);
}

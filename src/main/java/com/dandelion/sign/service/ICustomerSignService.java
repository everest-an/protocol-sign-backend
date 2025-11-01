package com.dandelion.sign.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dandelion.sign.bean.parameterPM.customersign.CustomerSignForm;
import com.dandelion.sign.bean.parameterPM.customersign.CustomerSignPageForm;
import com.dandelion.sign.bean.parameterPM.customersign.CustomerSignUpdateForm;
import com.dandelion.sign.bean.tableDO.CustomerSign;
import com.dandelion.sign.bean.tableVO.CustomerSignVO;
import com.dandelion.sign.webApi.bean.PM.CustomerContractPageSignWebForm;
import com.dandelion.sign.webApi.bean.VO.ContractWebVO;

import java.util.List;

/**
 * <p>
 * CustomerSign服务类
 * </p>
 *
 * @author Nathan
 * @since 2023-04-19
 */
public interface ICustomerSignService extends IService<CustomerSign> {
    /**
     * 保存信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer save(CustomerSignForm record);

    /**
     * 根据主键更新信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer updateById(CustomerSignUpdateForm record);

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
    CustomerSignVO selectById(String id);

    /**
     * 根据主键查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    List<CustomerSignVO> selectAll(CustomerSignForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<CustomerSignVO> selectPage(CustomerSignPageForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<CustomerSignVO> selectPage(CustomerSignPageForm record, QueryWrapper<CustomerSign> wrapper);

    IPage<ContractWebVO> selectPageForWeb(CustomerContractPageSignWebForm param);
}

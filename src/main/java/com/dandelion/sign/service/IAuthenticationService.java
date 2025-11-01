package com.dandelion.sign.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dandelion.sign.bean.parameterPM.authentication.AuthenticationForm;
import com.dandelion.sign.bean.parameterPM.authentication.AuthenticationPageForm;
import com.dandelion.sign.bean.parameterPM.authentication.AuthenticationUpdateForm;
import com.dandelion.sign.bean.tableDO.Authentication;
import com.dandelion.sign.bean.tableVO.AuthenticationVO;

import java.util.List;

/**
 * <p>
 * Authentication服务类
 * </p>
 *
 * @author Nathan
 * @since 2023-07-04
 */
public interface IAuthenticationService extends IService<Authentication> {
    /**
     * 保存信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer save(AuthenticationForm record);

    /**
     * 根据主键更新信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer updateById(AuthenticationUpdateForm record);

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
    AuthenticationVO selectById(String id);

    /**
     * 根据主键查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    List<AuthenticationVO> selectAll(AuthenticationForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<AuthenticationVO> selectPage(AuthenticationPageForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<AuthenticationVO> selectPage(AuthenticationPageForm record, QueryWrapper<Authentication> wrapper);

    String callBack(String notifyData);
}

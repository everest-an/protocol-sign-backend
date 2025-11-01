package com.dandelion.sign.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.verifycode.VerifyCodeForm;
import com.dandelion.sign.bean.parameterPM.verifycode.VerifyCodePageForm;
import com.dandelion.sign.bean.parameterPM.verifycode.VerifyCodeUpdateForm;
import com.dandelion.sign.bean.tableDO.VerifyCode;
import com.dandelion.sign.bean.tableVO.VerifyCodeVO;

import javax.mail.MessagingException;
import java.util.List;

/**
 * <p>
 * VerifyCode服务类
 * </p>
 *
 * @author Nathan
 * @since 2023-04-17
 */
public interface IVerifyCodeService extends IService<VerifyCode> {
    /**
     * 保存信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer save(VerifyCodeForm record);

    /**
     * 根据主键更新信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer updateById(VerifyCodeUpdateForm record);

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
    VerifyCodeVO selectById(String id);

    /**
     * 根据主键查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    List<VerifyCodeVO> selectAll(VerifyCodeForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<VerifyCodeVO> selectPage(VerifyCodePageForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<VerifyCodeVO> selectPage(VerifyCodePageForm record, QueryWrapper<VerifyCode> wrapper);

    ResponseResult sendEmailCode(String emailAddress) throws MessagingException;

    String queryCodeByPhone(String emailAddress);
}

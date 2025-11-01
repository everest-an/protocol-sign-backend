package com.dandelion.sign.service;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.dandelion.sign.bean.tableDO.CustomerPay;
import com.dandelion.sign.bean.parameterPM.customerpay.CustomerPayForm;
import com.dandelion.sign.bean.parameterPM.customerpay.CustomerPayPageForm;
import com.dandelion.sign.bean.parameterPM.customerpay.CustomerPayUpdateForm;
import com.dandelion.sign.bean.tableVO.CustomerPayVO;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * CustomerPay服务类
 * </p>
 *
 * @author Nathan
 * @since 2023-05-29
 */
public interface ICustomerPayService extends IService<CustomerPay> {
        /**
        * 保存信息对象
        * @param record 信息对象
        * @return 影响记录数
        */
        Integer save(CustomerPayForm record);

        /**
        * 根据主键更新信息对象
        * @param record 信息对象
        * @return 影响记录数
        */
        Integer updateById(CustomerPayUpdateForm record);

        /**
        * 根据主键删除信息对象
        * 逻辑删除,字段改为删除态
        * @param id 主键
        * @return 影响记录数
        */
        Integer deleteById(String id);

        /**
        * 根据主键查询信息对象
        * @param id 主键
        * @return 信息对象
        */
    CustomerPayVO selectById(String id);

        /**
        * 根据主键查询信息对象
        * @param record 查询请求条件
        * @return 信息列表
        */
        List<CustomerPayVO> selectAll(CustomerPayForm record);

        /**
        * 分页查询信息对象
        * @param record 查询请求条件
        * @return 信息列表
        */
        IPage<CustomerPayVO> selectPage(CustomerPayPageForm record);

        /**
 * 分页查询信息对象
 * @param record 查询请求条件
 * @return 信息列表
 */
        IPage<CustomerPayVO> selectPage(CustomerPayPageForm record, QueryWrapper<CustomerPay> wrapper);

    List<CustomerPayVO> queryPayStatus();


    Integer updateCustomerNumber(CustomerPayUpdateForm customerPayUpdateForm);
}

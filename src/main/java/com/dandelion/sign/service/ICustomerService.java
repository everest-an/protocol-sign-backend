package com.dandelion.sign.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.customer.CustomerForm;
import com.dandelion.sign.bean.parameterPM.customer.CustomerPageForm;
import com.dandelion.sign.bean.parameterPM.customer.CustomerUpdateForm;
import com.dandelion.sign.bean.tableDO.Customer;
import com.dandelion.sign.bean.tableVO.CustomerVO;
import com.dandelion.sign.webApi.bean.PM.CustomerAddressWebPM;
import com.dandelion.sign.webApi.bean.PM.CustomerWebPM;
import org.bitcoinj.crypto.MnemonicException;

import java.util.List;

/**
 * <p>
 * Customer服务类
 * </p>
 *
 * @author Nathan
 * @since 2023-04-17
 */
public interface ICustomerService extends IService<Customer> {
    /**
     * 保存信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer save(CustomerForm record);

    /**
     * 根据主键更新信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer updateById(CustomerUpdateForm record);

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
    CustomerVO selectById(String id);

    /**
     * 根据主键查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    List<CustomerVO> selectAll(CustomerForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<CustomerVO> selectPage(CustomerPageForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<CustomerVO> selectPage(CustomerPageForm record, QueryWrapper<Customer> wrapper);

    String insertForWeb(CustomerForm userForm) throws MnemonicException.MnemonicLengthException;

    String insertBackNumberForWeb(CustomerForm userForm) throws MnemonicException.MnemonicLengthException;

    /**
     * @param customerWebPM
     * @return
     */
    ResponseResult queryInfoByEmail(CustomerWebPM customerWebPM);


    CustomerVO selectCustomerToken();

    CustomerVO selectCustomerTokenNoError();

    ResponseResult queryInfoByAccountAddress(CustomerAddressWebPM customerWebPM);

    ResponseResult queryInfo();

    String insertAuthForWeb(CustomerForm userForm);
}

package com.dandelion.sign.service.impl;

import cn.hutool.core.exceptions.ValidateException;
import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.enums.CodeEnum;
import com.dandelion.sign.bean.parameterPM.chaininfo.ChainInfoForm;
import com.dandelion.sign.bean.parameterPM.customer.CustomerForm;
import com.dandelion.sign.bean.parameterPM.customer.CustomerPageForm;
import com.dandelion.sign.bean.parameterPM.customer.CustomerUpdateForm;
import com.dandelion.sign.bean.tableDO.Customer;
import com.dandelion.sign.bean.tableVO.CustomerVO;
import com.dandelion.sign.exception.MyException;
import com.dandelion.sign.exception.ResultCode;
import com.dandelion.sign.filter.JwtHelper;
import com.dandelion.sign.mapper.CustomerMapper;
import com.dandelion.sign.service.IChainInfoService;
import com.dandelion.sign.service.ICustomerService;
import com.dandelion.sign.utils.WalletUtils;
import com.dandelion.sign.webApi.bean.PM.CustomerAddressWebPM;
import com.dandelion.sign.webApi.bean.PM.CustomerWebPM;
import lombok.SneakyThrows;
import org.apache.commons.lang3.StringUtils;
import org.bitcoinj.crypto.MnemonicException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.CollectionUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

/**
 * <p>
 * Customer服务实现类
 * </p>
 *
 * @author Nathan
 * @since 2023-04-17
 */
@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements ICustomerService {
    @Autowired
    private IChainInfoService chainInfoService;
    @Autowired
    private JwtHelper jwtHelper;

    @Override
    public Integer save(CustomerForm record) {
        Customer data = this.convertDO(record);
        data.setCreateTime(new Date());
        return baseMapper.insert(data);
    }

    @Override
    public Integer updateById(CustomerUpdateForm record) {
        Customer data = this.convertDO(record);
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
    public CustomerVO selectById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new ValidateException(ResponseResult.PARAM_EMPTY);
        }
        Customer data = baseMapper.selectById(id);
        if (data == null) {
            return null;
        }
        CustomerVO vo = new CustomerVO();
        BeanUtils.copyProperties(data, vo);
        return vo;
    }

    @Override
    public List<CustomerVO> selectAll(CustomerForm record) {
        Customer data = this.convertDO(record);
        QueryWrapper<Customer> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        List<Customer> list = baseMapper.selectList(queryWrapper);
        return this.convert(list);
    }

    @Override
    public IPage<CustomerVO> selectPage(CustomerPageForm record) {
        // form -> do 转换
        Customer data = this.convertDO(record);
        // 分页数据设置
        Page<Customer> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        QueryWrapper<Customer> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        IPage<Customer> list = baseMapper.selectPage(page, queryWrapper);
        IPage<CustomerVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    public IPage<CustomerVO> selectPage(CustomerPageForm record, QueryWrapper<Customer> queryWrapper) {
        // form -> do 转换
        Customer data = this.convertDO(record);
        // 分页数据设置
        Page<Customer> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        IPage<Customer> list = baseMapper.selectPage(page, queryWrapper);
        IPage<CustomerVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    @Transactional
    public String insertForWeb(CustomerForm userForm) throws MnemonicException.MnemonicLengthException {
        String emailAddress = userForm.getEmailAddress();
        //用户编号
        String customerNumber = UUID.randomUUID().toString().replace("-", "");
        /**
         * 创建链账户
         */
        HashMap wallet = WalletUtils.createWallet();
        Object address = wallet.get("address");
        Object mnemonic = wallet.get("mnemonic");
        Object privateKey = wallet.get("privateKey");
        Object publicKey = wallet.get("publicKey");
        try {
            /**
             * 创建用户信息
             */
            CustomerForm customerForm = new CustomerForm();
            customerForm.setEmailAddress(emailAddress);
            customerForm.setNickName("账户");
            customerForm.setCustomerNumber(customerNumber);
            customerForm.setSource(0);
            customerForm.setAccountAddress((String) address);
            customerForm.setFreeState(0);
            Integer save2 = this.save(customerForm);
            if (save2 < 1) {
                throw new MyException(ResultCode.FAIL.getCode(), ResultCode.FAIL.getMsg(), "", "");
            }
            /**
             * 存储链信息
             */
            ChainInfoForm chainInfoForm = new ChainInfoForm();
            chainInfoForm.setCustomerNumber(customerNumber);
            chainInfoForm.setAccountAddress((String) address);
            chainInfoForm.setMnemonic(JSONArray.toJSONString(mnemonic));
            chainInfoForm.setPrivateKey((String) privateKey);
            chainInfoForm.setPublicKey((String) publicKey);
            Integer save = chainInfoService.save(chainInfoForm);
            if (save < 1) {
                throw new MyException(ResultCode.FAIL.getCode(), ResultCode.FAIL.getMsg(), "", "");
            }
        } catch (Exception e) {
            e.printStackTrace();
            //手动回滚
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return null;
        }
        return (String) address;
    }

    @Override
    @Transactional
    public String insertBackNumberForWeb(CustomerForm userForm) throws MnemonicException.MnemonicLengthException {
        String emailAddress = userForm.getEmailAddress();
        //用户编号
        String customerNumber = UUID.randomUUID().toString().replace("-", "");
        /**
         * 创建链账户
         */
        HashMap wallet = WalletUtils.createWallet();
        Object address = wallet.get("address");
        Object mnemonic = wallet.get("mnemonic");
        Object privateKey = wallet.get("privateKey");
        Object publicKey = wallet.get("publicKey");
        try {
            /**
             * 创建用户信息
             */
            CustomerForm customerForm = new CustomerForm();
            customerForm.setEmailAddress(emailAddress);
            customerForm.setNickName("账户");
            customerForm.setCustomerNumber(customerNumber);
            customerForm.setSource(0);
            customerForm.setAccountAddress((String) address);
            customerForm.setFreeState(0);
            Integer save2 = this.save(customerForm);
            if (save2 < 1) {
                throw new MyException(ResultCode.FAIL.getCode(), ResultCode.FAIL.getMsg(), "", "");
            }
            /**
             * 存储链信息
             */
            ChainInfoForm chainInfoForm = new ChainInfoForm();
            chainInfoForm.setCustomerNumber(customerNumber);
            chainInfoForm.setAccountAddress((String) address);
            chainInfoForm.setMnemonic(JSONArray.toJSONString(mnemonic));
            chainInfoForm.setPrivateKey((String) privateKey);
            chainInfoForm.setPublicKey((String) publicKey);
            Integer save = chainInfoService.save(chainInfoForm);
            if (save < 1) {
                throw new MyException(ResultCode.FAIL.getCode(), ResultCode.FAIL.getMsg(), "", "");
            }
        } catch (Exception e) {
            e.printStackTrace();
            //手动回滚
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return null;
        }
        return customerNumber;
    }

    @Override
    @Transactional
    public String insertAuthForWeb(CustomerForm userForm) {
        String accountAddress = userForm.getAccountAddress();
        //用户编号
        String customerNumber = UUID.randomUUID().toString().replace("-", "");
        /**
         * 创建链账户
         */
        try {
            /**
             * 创建用户信息
             */
            CustomerForm customerForm = new CustomerForm();
            customerForm.setNickName("账户");
            customerForm.setCustomerNumber(customerNumber);
            customerForm.setSource(1);
            customerForm.setAccountAddress(accountAddress);
            customerForm.setFreeState(0);
            Integer save2 = this.save(customerForm);
            if (save2 < 1) {
                throw new MyException(ResultCode.FAIL.getCode(), ResultCode.FAIL.getMsg(), "", "");
            }
        } catch (Exception e) {
            e.printStackTrace();
            //手动回滚
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return null;
        }
        return accountAddress;
    }

    @Override
    public ResponseResult queryInfoByEmail(CustomerWebPM customerWebPM) {
        ResponseResult<Object> objectResponseResult = new ResponseResult<>();
        QueryWrapper<Customer> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("email_address", customerWebPM.getEmailAddress());
        List<Customer> customers = baseMapper.selectList(queryWrapper);
        if (CollectionUtils.isEmpty(customers)) {
            objectResponseResult.setCodeEnum(CodeEnum.NOEXIST);
            return objectResponseResult;
        }
        HashMap<Object, Object> objectObjectHashMap = new HashMap<>();
        objectObjectHashMap.put("emailAddress", customerWebPM.getEmailAddress());
        objectObjectHashMap.put("accountAddress", customers.get(0).getAccountAddress());
        objectResponseResult.setResults(objectObjectHashMap);
        return objectResponseResult;
    }

    @Override
    public ResponseResult queryInfoByAccountAddress(CustomerAddressWebPM customerWebPM) {
        ResponseResult<Object> objectResponseResult = new ResponseResult<>();
        QueryWrapper<Customer> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("account_address", customerWebPM.getAccountAddress());
        List<Customer> customers = baseMapper.selectList(queryWrapper);
        if (CollectionUtils.isEmpty(customers)) {
            objectResponseResult.setCodeEnum(CodeEnum.NOEXIST);
            return objectResponseResult;
        }
        HashMap<Object, Object> objectObjectHashMap = new HashMap<>();
        objectObjectHashMap.put("emailAddress", customers.get(0).getEmailAddress());
        objectObjectHashMap.put("accountAddress", customerWebPM.getAccountAddress());
        objectResponseResult.setResults(objectObjectHashMap);
        return objectResponseResult;
    }

    @Override
    public ResponseResult queryInfo() {
        CustomerVO customerVO = this.selectCustomerToken();
        return ResponseResult.setData(customerVO);
    }

    @Override
    public CustomerVO selectCustomerToken() {
        CustomerVO loginInfo = null;
        try {
            HttpServletRequest servletRequest = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
            String authToken = servletRequest.getHeader("token");
            String usernameFromToken = jwtHelper.getUsernameFromToken(authToken);
            // 去数据库获取用户信息
            CustomerForm customerForm = new CustomerForm();
            customerForm.setAccountAddress(usernameFromToken);
            customerForm.setStatus(0);
            List<CustomerVO> customerVOList = selectAll(customerForm);
            loginInfo = null;
            if (customerVOList != null && customerVOList.size() > 0) {
                loginInfo = customerVOList.get(0);
            }
            if (null == loginInfo || null == loginInfo.getId()) {
                throw new MyException(ResultCode.UNAUTHORIZED.getCode(), ResultCode.UNAUTHORIZED.getMsg(), "", "");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new MyException(ResultCode.UNAUTHORIZED.getCode(), ResultCode.UNAUTHORIZED.getMsg(), "", "");
        }
        return loginInfo;
    }

    @Override
    public CustomerVO selectCustomerTokenNoError() {
        CustomerVO loginInfo = null;
        try {
            HttpServletRequest servletRequest = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
            String authToken = servletRequest.getHeader("token");
            String usernameFromToken = jwtHelper.getUsernameFromToken(authToken);
            // 去数据库获取用户信息
            CustomerForm customerForm = new CustomerForm();
            customerForm.setAccountAddress(usernameFromToken);
            customerForm.setStatus(0);
            List<CustomerVO> customerVOList = selectAll(customerForm);
            loginInfo = null;
            if (customerVOList != null && customerVOList.size() > 0) {
                loginInfo = customerVOList.get(0);
            }
            if (null == loginInfo || null == loginInfo.getId()) {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return loginInfo;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private Customer convertDO(CustomerPageForm form) {
        Customer data = new Customer();
        data.setCustomerNumber(form.getCustomerNumber());
        data.setNickName(form.getNickName());
        data.setAvatar(form.getAvatar());
        data.setPhone(form.getPhone());
        data.setEmailAddress(form.getEmailAddress());
        data.setAuth(form.getAuth());
        data.setPassword(form.getPassword());
        data.setPhoneStatus(form.getPhoneStatus());
        data.setIdCardName(form.getIdCardName());
        data.setIdCardNum(form.getIdCardNum());
        data.setIdCardStatus(form.getIdCardStatus());
        data.setPwdUpdateDate(form.getPwdUpdateDate());
        data.setStatus(form.getStatus());
        data.setIdentityStatus(form.getIdentityStatus());
        data.setSource(form.getSource());
        data.setAccountAddress(form.getAccountAddress());
        data.setFreeState(form.getFreeState());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private Customer convertDO(CustomerForm form) {
        Customer data = new Customer();

        data.setCustomerNumber(form.getCustomerNumber());
        data.setNickName(form.getNickName());
        data.setAvatar(form.getAvatar());
        data.setPhone(form.getPhone());
        data.setEmailAddress(form.getEmailAddress());
        data.setAuth(form.getAuth());
        data.setPassword(form.getPassword());
        data.setPhoneStatus(form.getPhoneStatus());
        data.setIdCardName(form.getIdCardName());
        data.setIdCardNum(form.getIdCardNum());
        data.setIdCardStatus(form.getIdCardStatus());
        data.setPwdUpdateDate(form.getPwdUpdateDate());
        data.setStatus(form.getStatus());
        data.setIdentityStatus(form.getIdentityStatus());
        data.setSource(form.getSource());
        data.setAccountAddress(form.getAccountAddress());
        data.setFreeState(form.getFreeState());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private Customer convertDO(CustomerUpdateForm form) {
        Customer data = new Customer();
        data.setId(form.getId());
        data.setCustomerNumber(form.getCustomerNumber());
        data.setNickName(form.getNickName());
        data.setAvatar(form.getAvatar());
        data.setPhone(form.getPhone());
        data.setEmailAddress(form.getEmailAddress());
        data.setAuth(form.getAuth());
        data.setPassword(form.getPassword());
        data.setPhoneStatus(form.getPhoneStatus());
        data.setIdCardName(form.getIdCardName());
        data.setIdCardNum(form.getIdCardNum());
        data.setIdCardStatus(form.getIdCardStatus());
        data.setPwdUpdateDate(form.getPwdUpdateDate());
        data.setStatus(form.getStatus());
        data.setIdentityStatus(form.getIdentityStatus());
        data.setSource(form.getSource());
        data.setAccountAddress(form.getAccountAddress());
        data.setFreeState(form.getFreeState());
        return data;
    }

    /**
     * Do -> VO
     *
     * @param list 对象
     * @return VO对象
     */
    private List<CustomerVO> convert(List<Customer> list) {
        List<CustomerVO> customerList = new ArrayList<>();
        if (CollectionUtils.isEmpty(list)) {
            return customerList;
        }
        for (Customer source : list) {
            CustomerVO target = new CustomerVO();
            BeanUtils.copyProperties(source, target);
            customerList.add(target);
        }
        return customerList;
    }
}

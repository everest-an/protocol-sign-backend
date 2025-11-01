package com.dandelion.sign.service.impl;

import cn.hutool.core.exceptions.ValidateException;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.verifycode.VerifyCodeForm;
import com.dandelion.sign.bean.parameterPM.verifycode.VerifyCodePageForm;
import com.dandelion.sign.bean.parameterPM.verifycode.VerifyCodeUpdateForm;
import com.dandelion.sign.bean.tableDO.VerifyCode;
import com.dandelion.sign.bean.tableVO.VerifyCodeVO;
import com.dandelion.sign.mapper.VerifyCodeMapper;
import com.dandelion.sign.service.IVerifyCodeService;
import com.dandelion.sign.utils.EmailUtil;
import com.dandelion.sign.utils.RandomUtils;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.mail.MessagingException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * VerifyCode服务实现类
 * </p>
 *
 * @author Nathan
 * @since 2023-04-17
 */
@Service
@Slf4j
public class VerifyCodeServiceImpl extends ServiceImpl<VerifyCodeMapper, VerifyCode> implements IVerifyCodeService {
    @Override
    public Integer save(VerifyCodeForm record) {
        VerifyCode data = this.convertDO(record);
        data.setCreateTime(new Date());
        return baseMapper.insert(data);
    }

    @Override
    public Integer updateById(VerifyCodeUpdateForm record) {
        VerifyCode data = this.convertDO(record);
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
    public VerifyCodeVO selectById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new ValidateException(ResponseResult.PARAM_EMPTY);
        }
        VerifyCode data = baseMapper.selectById(id);
        if (data == null) {
            return null;
        }
        VerifyCodeVO vo = new VerifyCodeVO();
        BeanUtils.copyProperties(data, vo);
        return vo;
    }

    @Override
    public List<VerifyCodeVO> selectAll(VerifyCodeForm record) {
        VerifyCode data = this.convertDO(record);
        QueryWrapper<VerifyCode> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        List<VerifyCode> list = baseMapper.selectList(queryWrapper);
        return this.convert(list);
    }

    @Override
    public IPage<VerifyCodeVO> selectPage(VerifyCodePageForm record) {
        // form -> do 转换
        VerifyCode data = this.convertDO(record);
        // 分页数据设置
        Page<VerifyCode> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        QueryWrapper<VerifyCode> queryWrapper = new QueryWrapper<>();
        queryWrapper.setEntity(data);
        IPage<VerifyCode> list = baseMapper.selectPage(page, queryWrapper);
        IPage<VerifyCodeVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    public IPage<VerifyCodeVO> selectPage(VerifyCodePageForm record, QueryWrapper<VerifyCode> queryWrapper) {
        // form -> do 转换
        VerifyCode data = this.convertDO(record);
        // 分页数据设置
        Page<VerifyCode> page = new Page<>(record.getCurrent(), record.getSize());
        // 查询条件
        IPage<VerifyCode> list = baseMapper.selectPage(page, queryWrapper);
        IPage<VerifyCodeVO> iPage = new Page<>();
        iPage.setRecords(this.convert(list.getRecords()));
        iPage.setCurrent(list.getCurrent());
        iPage.setSize(list.getSize());
        iPage.setTotal(list.getTotal());
        iPage.setPages(list.getPages());
        return iPage;
    }

    @Override
    public ResponseResult sendEmailCode(String emailAddress) throws MessagingException {
        if (StringUtils.isBlank(emailAddress)) {
            throw new ValidateException(ResponseResult.PARAM_EMPTY);
        }
        QueryWrapper<VerifyCode> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("email_address", emailAddress);
        List<VerifyCode> verifyCodes = baseMapper.selectList(queryWrapper);
        if (null != verifyCodes && verifyCodes.size() > 0) {
            for (VerifyCode sm : verifyCodes) {
                baseMapper.deleteById(sm.getId());
            }
        }
        String randomNum = RandomUtils.getRandomNum(6);
        log.info("验证码{}", randomNum);
        String content = EmailUtil.sendMailVerifyCode(emailAddress, randomNum);
        VerifyCodeForm sms1 = new VerifyCodeForm();
        sms1.setCode(randomNum);
        sms1.setEmailAddress(emailAddress);
        sms1.setContent(content);
        Integer save = this.save(sms1);
        if (save > 0) {
            return ResponseResult.success();
        } else {
            return ResponseResult.fail();
        }
    }
    public String queryCodeByPhone(String emailAddress) {
        if (StringUtils.isBlank(emailAddress)) {
           return null;
        }
        QueryWrapper<VerifyCode> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("email_address", emailAddress);
        queryWrapper.orderByDesc("create_time");
        queryWrapper.last("limit 1");
        List<VerifyCode> sms = baseMapper.selectList(queryWrapper);
        if (null != sms && sms.size() > 0) {
            long time = sms.get(0).getCreateTime().getTime();
            //三分钟时效
            if (System.currentTimeMillis() - time <= 60 * 10 * 1000) {
                return sms.get(0).getCode();
            }
        }
        return null;
    }
    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private VerifyCode convertDO(VerifyCodePageForm form) {
        VerifyCode data = new VerifyCode();
        data.setEmailAddress(form.getEmailAddress());
        data.setCode(form.getCode());
        data.setContent(form.getContent());
        data.setPhone(form.getPhone());
        data.setType(form.getType());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private VerifyCode convertDO(VerifyCodeForm form) {
        VerifyCode data = new VerifyCode();

        data.setEmailAddress(form.getEmailAddress());
        data.setCode(form.getCode());
        data.setContent(form.getContent());
        data.setPhone(form.getPhone());
        data.setType(form.getType());
        return data;
    }

    /**
     * Form -> Do
     *
     * @param form 对象
     * @return Do对象
     */
    private VerifyCode convertDO(VerifyCodeUpdateForm form) {
        VerifyCode data = new VerifyCode();
        data.setId(form.getId());
        data.setEmailAddress(form.getEmailAddress());
        data.setCode(form.getCode());
        data.setContent(form.getContent());
        data.setPhone(form.getPhone());
        data.setType(form.getType());
        return data;
    }

    /**
     * Do -> VO
     *
     * @param list 对象
     * @return VO对象
     */
    private List<VerifyCodeVO> convert(List<VerifyCode> list) {
        List<VerifyCodeVO> verifyCodeList = new ArrayList<>();
        if (CollectionUtils.isEmpty(list)) {
            return verifyCodeList;
        }
        for (VerifyCode source : list) {
            VerifyCodeVO target = new VerifyCodeVO();
            BeanUtils.copyProperties(source, target);
            verifyCodeList.add(target);
        }
        return verifyCodeList;
    }
}

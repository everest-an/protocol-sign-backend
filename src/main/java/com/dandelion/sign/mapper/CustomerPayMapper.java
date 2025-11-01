package com.dandelion.sign.mapper;

import com.dandelion.sign.bean.tableDO.CustomerPay;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.stereotype.Component;
import org.apache.ibatis.annotations.Mapper;
/**
 * <p>
 * CustomerPayMapper 接口
 * </p>
 *
 * @author Nathan
 * @since 2023-05-29
 */
@Component
@Mapper
public interface CustomerPayMapper extends BaseMapper<CustomerPay> {

        }

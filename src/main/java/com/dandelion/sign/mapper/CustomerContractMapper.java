package com.dandelion.sign.mapper;

import com.dandelion.sign.bean.tableDO.CustomerContract;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.stereotype.Component;
import org.apache.ibatis.annotations.Mapper;
/**
 * <p>
 * CustomerContractMapper 接口
 * </p>
 *
 * @author Nathan
 * @since 2023-04-18
 */
@Component
@Mapper
public interface CustomerContractMapper extends BaseMapper<CustomerContract> {

        }

package com.dandelion.sign.mapper;

import com.dandelion.sign.bean.tableDO.Customer;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.stereotype.Component;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * CustomerMapper 接口
 * </p>
 *
 * @author Nathan
 * @since 2023-04-17
 */
@Component
@Mapper
public interface CustomerMapper extends BaseMapper<Customer> {

}

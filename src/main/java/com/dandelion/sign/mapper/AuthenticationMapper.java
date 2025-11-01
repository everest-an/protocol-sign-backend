package com.dandelion.sign.mapper;

import com.dandelion.sign.bean.tableDO.Authentication;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.stereotype.Component;
import org.apache.ibatis.annotations.Mapper;
/**
 * <p>
 * AuthenticationMapper 接口
 * </p>
 *
 * @author Nathan
 * @since 2023-07-04
 */
@Component
@Mapper
public interface AuthenticationMapper extends BaseMapper<Authentication> {

        }

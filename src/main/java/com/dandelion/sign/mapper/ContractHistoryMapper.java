package com.dandelion.sign.mapper;

import com.dandelion.sign.bean.tableDO.ContractHistory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.stereotype.Component;
import org.apache.ibatis.annotations.Mapper;
/**
 * <p>
 * ContractHistoryMapper 接口
 * </p>
 *
 * @author Nathan
 * @since 2023-04-19
 */
@Component
@Mapper
public interface ContractHistoryMapper extends BaseMapper<ContractHistory> {

        }

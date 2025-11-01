package com.dandelion.sign.mapper;

import com.dandelion.sign.bean.tableDO.FaceHistory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.springframework.stereotype.Component;
import org.apache.ibatis.annotations.Mapper;
/**
 * <p>
 * FaceHistoryMapper 接口
 * </p>
 *
 * @author Nathan
 * @since 2023-06-16
 */
@Component
@Mapper
public interface FaceHistoryMapper extends BaseMapper<FaceHistory> {

        }

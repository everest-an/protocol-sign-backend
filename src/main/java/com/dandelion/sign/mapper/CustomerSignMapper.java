package com.dandelion.sign.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dandelion.sign.bean.tableDO.CustomerSign;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

/**
 * <p>
 * CustomerSignMapper 接口
 * </p>
 *
 * @author Nathan
 * @since 2023-04-19
 */
@Component
@Mapper
public interface CustomerSignMapper extends BaseMapper<CustomerSign> {

    // @Select("select s. from tbl_customer_sign s " +
    //         " left join tbl_customer_contract c on s.file_code=c.file_code " +
    //         "${ew.customSqlSegment} ")
    // IPage<CustomerSign> selectPageForWeb(Page<CustomerSign> page, @Param(Constants.WRAPPER) QueryWrapper<CustomerSign> queryWrapperCustomerSign);
}

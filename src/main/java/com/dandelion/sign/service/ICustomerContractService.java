package com.dandelion.sign.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.dandelion.sign.bean.ResponseResult;
import com.dandelion.sign.bean.parameterPM.customercontract.CustomerContractForm;
import com.dandelion.sign.bean.parameterPM.customercontract.CustomerContractPageForm;
import com.dandelion.sign.bean.parameterPM.customercontract.CustomerContractUpdateForm;
import com.dandelion.sign.bean.tableDO.CustomerContract;
import com.dandelion.sign.bean.tableVO.CustomerContractVO;
import com.dandelion.sign.webApi.bean.PM.CustomerContractByAuthorForm;
import com.dandelion.sign.webApi.bean.PM.CustomerContractPageWebForm;
import com.dandelion.sign.webApi.bean.PM.CustomerContractSignForm;
import com.dandelion.sign.webApi.bean.PM.LoadContractForm;
import com.itextpdf.text.DocumentException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

/**
 * <p>
 * CustomerContract服务类
 * </p>
 *
 * @author Nathan
 * @since 2023-04-18
 */
public interface ICustomerContractService extends IService<CustomerContract> {
    /**
     * 保存信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer save(CustomerContractForm record);

    /**
     * 根据主键更新信息对象
     *
     * @param record 信息对象
     * @return 影响记录数
     */
    Integer updateById(CustomerContractUpdateForm record);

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
    CustomerContractVO selectById(String id);

    /**
     * 根据主键查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    List<CustomerContractVO> selectAll(CustomerContractForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<CustomerContractVO> selectPage(CustomerContractPageForm record);

    /**
     * 分页查询信息对象
     *
     * @param record 查询请求条件
     * @return 信息列表
     */
    IPage<CustomerContractVO> selectPage(CustomerContractPageForm record, QueryWrapper<CustomerContract> wrapper);

    IPage<CustomerContractVO> selectPageForWeb(CustomerContractPageWebForm param) throws Exception;

    /*
     *发起人上传合同
     */
    ResponseResult saveForWeb(MultipartFile file, CustomerContractByAuthorForm param) throws Exception;

    ResponseEntity loadContract(LoadContractForm param) throws IOException, DocumentException;

    /**
     * 签署人上传合同
     *
     * @param file
     * @param param
     * @return
     */
    ResponseResult saveForWebByUser(MultipartFile file, CustomerContractSignForm param) throws IOException, DocumentException;

    ResponseResult loadContractUrl(LoadContractForm param) throws IOException, DocumentException;

    List<CustomerContractVO> selectIdByCustomerNumber(String customerNumber);
}

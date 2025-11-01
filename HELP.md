###  事务操作回滚
* 1.service实现类上添加   @Transactional  
   小提示:@Transactional默认只回滚RunTimeException级别，如果需要回滚到Exception级别才需要指定@Transactional(rollbackFor=Exception.class) ，表示Exception级别及一下均会回滚,Excetion子类只有RuntimeException和IOException
* 2.方法内的事务的代码块   catch 异常下 添加 如下代码
        try{}
        catch (Exception e) {
            logger.error(e.getMessage(),e);
            //手动回滚
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        }
       
       以上两步骤.缺一不可!!!!!!!!!!!!!!!!!
      
###  逆向工程查询sql 返回结果某一字段返回null (实体类也一一对应)
 *  解决方案:查看是不是返回字段数据过长 
 
     搜索结果包含大字段类型，则必须使用  Mapper.selectByExampleWithBLOBs();
     无需检索大字段，则使用  selectByExample；
     
###  查询时间 返回格式
   * 在实体类的时间字段上添加
   *  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
     
     
  
/**
 * httpRequest根据获取用户信息
 */        
 ICompanyUserAccountService
    CompanyUserAccountVO selectCompanyToken ();
    
    
##根据token获取小程序信息
CustomerVO vo = customerImpl.selectCustomerToken();
Integer miniProId = vo.getMiniProId();
Integer customerId = vo.getId();

##根据token获取平台信息 
CompanyUserAccountVO vo = companyUserAccountImpl.selectCompanyToken();
Integer miniProId = vo.getMiniProId();
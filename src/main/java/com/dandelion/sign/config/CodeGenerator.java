package com.dandelion.sign.config;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.core.exceptions.MybatisPlusException;
import com.baomidou.mybatisplus.core.toolkit.StringPool;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.generator.AutoGenerator;
import com.baomidou.mybatisplus.generator.InjectionConfig;
import com.baomidou.mybatisplus.generator.config.*;
import com.baomidou.mybatisplus.generator.config.converts.MySqlTypeConvert;
import com.baomidou.mybatisplus.generator.config.po.TableInfo;
import com.baomidou.mybatisplus.generator.config.rules.DbColumnType;
import com.baomidou.mybatisplus.generator.config.rules.IColumnType;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;

import java.util.*;

// 演示例子，执行 main 方法控制台输入模块表名回车自动生成对应项目目录中
public class CodeGenerator {
    /**
     * 包名
     */
    private static final String PACKAGE_NAME = "com.dandelion";
    /**
     * 模块名称
     */
    private static final String MODULE_NAME = "integral";
    /**
     * 输出文件的路径
     */
    private static final String OUT_PATH = "C:\\develop\\code";
    /**
     * 代码生成者
     */
    private static final String AUTHOR = "Shanice";

    /**
     * JDBC相关配置
     */
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://rm-2zee28k1n7zndw92goo.mysql.rds.aliyuncs.com/minipro_dev?useUnicode=true&useSSL=false&characterEncoding=utf8";
    private static final String USER_NAME = "integral";
    private static final String PASSWORD = "integral@2019";

    private static boolean isOverEntity = true;
    private static boolean isOverController = true;
    private static boolean isOverService = false;
    private static boolean isOverServiceImpl = false;
    private static boolean isOverMapper = true;
    private static boolean isOverXml = true;
    private static String entity = "bean.tableDO";
    private static String mapper = "iMapper";
    private static String service = "service";
    private static String impl = "service.impl";
    private static String controller = "controller";
    private static String [] baseDir = {entity, mapper, service, impl, controller};
    private static String entityVM = "templates/templatesMybatis/entity.java";
    private static String controllerVM ="templates/templatesMybatis/controller.java";
    private static String serviceVM = "templates/templatesMybatis/service.java";
    private static String serviceImplVM = "templates/templatesMybatis/serviceImpl.java";
    private static String mapperVM = "templates/templatesMybatis/mapper.java";
    private static String xmlVM = "";


    public static void main(String[] args) {

        String projectPath = System.getProperty("user.dir");
        String path=projectPath + "/src/main/java";
        // 全局配置
        GlobalConfig gc = new GlobalConfig();
        gc.setActiveRecord(false);// 是否支持AR模式
        gc.setAuthor(AUTHOR);// 作者
        gc.setIdType(IdType.AUTO); // 主键策略
        gc.setSwagger2(true); // 使用Swagger
        gc.setOutputDir(path); // 生成路径
        gc.setFileOverride(true); // 文件覆盖
        gc .setIdType(IdType.AUTO); // 主键策略
        gc.setServiceName("I%sService").setServiceImplName("%sServiceImpl")
                .setControllerName("%sController").setXmlName("%sMapper")
                .setOpen(false)
                .setBaseResultMap(true) // XML ResultMap
                .setBaseColumnList(true); // XML columList;

        // 数据源配置
        DataSourceConfig dsc = new DataSourceConfig();
        dsc.setUrl(URL);
        // dsc.setSchemaName("public");
        dsc.setDriverName(DRIVER);
        dsc.setUsername(USER_NAME);
        dsc.setPassword(PASSWORD);
        dsc.setTypeConvert(new MySqlTypeConvert() {
            @Override
            public IColumnType processTypeConvert(GlobalConfig globalConfig, String fieldType) {
                if (fieldType.toLowerCase().contains("tinyint")) {
                    return DbColumnType.BOOLEAN;
                }
                //将数据库中datetime转换成date
                if (fieldType.toLowerCase().contains("datetime")) {
                    return DbColumnType.DATE;
                }
                return super.processTypeConvert(globalConfig, fieldType);
            }
        });

        // 包配置
        PackageConfig pc = new PackageConfig();
        // pc.setModuleName(scanner("模块名"));
        pc.setModuleName("integral");
        pc.setParent(PACKAGE_NAME);
        pc.setController("controller");
        pc.setService("service");
        pc.setServiceImpl("service.impl");
        pc.setMapper("iMapper");
        pc.setEntity("bean.tableDO");
        //   pc.setModuleName("tbl");

        // 策略配置
        StrategyConfig strategy = new StrategyConfig();
        strategy.setNaming(NamingStrategy.underline_to_camel);
        strategy.setColumnNaming(NamingStrategy.underline_to_camel);
        // strategy.setSuperEntityClass("com.dandelion.integral.bean.BaseEntity");
        strategy.setEntityLombokModel(true);
        strategy.setRestControllerStyle(true);
        // 公共父类
        // strategy.setSuperControllerClass("com.dandelion.integral.controller.BaseController");
        // 写于父类中的公共字段
        //  strategy.setSuperEntityColumns("id");
        strategy.setInclude(scanner("表名，多个英文逗号分割").split(","));
        // strategy.setInclude(new String[] { "tbl_product" }); // 需要生成的表
        strategy.setControllerMappingHyphenStyle(true);
        strategy.setTablePrefix("tbl_");
        strategy.setLogicDeleteFieldName("deleted"); // 逻辑删除字段名称
        InjectionConfig cfg = new InjectionConfig() {
            @Override
            public void initMap() {
                Map<String, Object> map = new HashMap<String, Object>();
                map.put("abc", this.getConfig().getGlobalConfig().getAuthor() + "-mp");
                this.setMap(map);
            }
        };
        String templatePath = "templates/templatesMybatis/mapper.xml.vm"; // 如果模板引擎是 velocity
        List<FileOutConfig> focList = new ArrayList<>(); // 自定义输出配置
        focList.add(new FileOutConfig(templatePath) { // 自定义配置会被优先输出
            @Override
            public String outputFile(TableInfo tableInfo) {
                // mapper自定义输出文件名
                return projectPath + "/src/main/resources/mybatis/mapper/" + tableInfo.getEntityName() + "Mapper"
                        + StringPool.DOT_XML;
            }
        });

        // ------------form vo 使用默认模板请注释-begin-----------
        templatePath = "templates/templatesMybatis/form.java.vm";
        focList.add(new FileOutConfig(templatePath) { // 自定义配置会被优先输出
            @Override
            public String outputFile(TableInfo tableInfo) {
                // form自定义输出文件名
                return projectPath+"/src/main/java/com/dandelion/integral/bean/parameterPM/" + tableInfo.getEntityName() + "Form"
                        + StringPool.DOT_JAVA;
            }
        });
        templatePath = "templates/templatesMybatis/vo.java.vm";
        focList.add(new FileOutConfig(templatePath) { // 自定义配置会被优先输出
            @Override
            public String outputFile(TableInfo tableInfo) {
                // VO自定义输出文件名
                return projectPath + "/src/main/java/com/dandelion/integral/bean/tableVO/" + tableInfo.getEntityName() + "VO"
                        + StringPool.DOT_JAVA;
            }
        });
        // ------------form vo 使用默认模板请注释-end-----------
        cfg.setFileOutConfigList(focList);

      String str =scanner("输入确定覆盖所有，否则任意输入后回车");
        TemplateConfig tc = initTemplateMyConfig(PACKAGE_NAME+"."+MODULE_NAME,path,str);

        // 代码生成器
        AutoGenerator mpg = new AutoGenerator();
        mpg.setCfg(cfg);
        mpg.setStrategy(strategy);
        mpg.setPackageInfo(pc);
        mpg.setGlobalConfig(gc);
        mpg.setDataSource(dsc);
        mpg.setTemplate(tc);
        mpg.execute();
    }
    /**
     * 根据自己的需要，修改哪些包下面的 要覆盖还是不覆盖
     * @param packageName
     */
    private static TemplateConfig initTemplateMyConfig(String packageName,String path,String  str) {
        TemplateConfig tc = new TemplateConfig();

            initVM(tc);
            if("确定".equals(str)) {
                }else {
                    tc.setController(null);
                    tc.setService(null);
                    tc.setServiceImpl(null);

                }
        return tc;
    }
    private static void initVM(TemplateConfig tc) {
        if(stringIsNotNull(entityVM)) {
            tc.setEntity(entityVM);
        }
        if(stringIsNotNull(mapperVM)) {
            tc.setMapper(mapperVM);
        }
        if(stringIsNotNull(serviceImplVM)) {
            tc.setServiceImpl(serviceImplVM);
        }
        if(stringIsNotNull(serviceVM)) {
            tc.setService(serviceVM);
        }
        //if(stringIsNotNull(xmlVM)) {
            tc.setXml(null);
        //}
        if(stringIsNotNull(controllerVM)) {
            tc.setController(controllerVM);
        }
    }
    /**
     * 简单判断字符串是不是为空
     * @param s
     * @return
     */
    private static boolean stringIsNotNull(String s) {
        if(null != s && !s.equals("") && s.length() > 0 && s.trim().length() > 0) {
            return true;
        }
        return false;
  }
    /**
     * <p>
     * 读取控制台内容
     * </p>
     */
    public static String scanner(String tip) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder help = new StringBuilder();
        help.append("请输入" + tip + "：");
        System.out.println(help.toString());
        if (scanner.hasNext()) {
            String ipt = scanner.next();
            if (StringUtils.isNotEmpty(ipt)) {
                return ipt;
            }
        }
        throw new MybatisPlusException("请输入正确的" + tip + "！");
    }
}

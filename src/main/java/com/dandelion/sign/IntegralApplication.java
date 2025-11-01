package com.dandelion.sign;

import com.dandelion.sign.utils.PrintApplicationInfo;
import org.mybatis.spring.annotation.MapperScan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.scheduling.annotation.EnableScheduling;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@SpringBootApplication
@EnableSwagger2
@MapperScan("com.dandelion.sign.mapper")
@MapperScan("com.baomidou.mybatisplus.core.mapper")
@MapperScan("com.dandelion.heyfoo.sign.mapper")
//@ServletComponentScan
//@ComponentScan(value = "org.springframework.mobile.device")
//配置拦截器
@ServletComponentScan(basePackages = {"com.dandelion.sign.filter"})
@EnableScheduling
@EnableCaching
public class IntegralApplication {
    private final static Logger logger = LoggerFactory.getLogger(IntegralApplication.class);
    public static void main(String[] args) {
      //  logger.debug("记录debug日志");
      //  logger.info("访问了index方法");
       // logger.error("记录了error错误日志");
        // 打印项目信息
        ConfigurableApplicationContext context = SpringApplication.run(IntegralApplication.class, args);
        PrintApplicationInfo.print(context);
        logger.info("项目启动成功");
      //  System.out.println("小程序平台启动成功");
    }
    /**
     * 1.需要定义一个convert转换消息的对象
     * 2.创建配置信息，加入配置信息：比如是否需要格式化返回的json
     * 3.converter中添加配置信息
     * 4.convert添加到converters当中
     */
    /*@Bean
    public HttpMessageConverters fastJsonHttpMessageConverters() {
        // 1.需要定义一个convert转换消息的对象
        FastJsonHttpMessageConverter fastConverter = new FastJsonHttpMessageConverter();

        //2.创建配置信息，加入配置信息：比如是否需要格式化返回的json
        FastJsonConfig fastJsonConfig = new FastJsonConfig();
        fastJsonConfig.setSerializerFeatures(SerializerFeature.PrettyFormat);

        //3.converter中添加配置信息
        fastConverter.setFastJsonConfig(fastJsonConfig);

        *//**
         *  设置json 返回格式和编码方式 处理乱码问题
         *//*
        List<MediaType> mediaTypeList=new ArrayList<>();
        mediaTypeList.add(MediaType.APPLICATION_JSON_UTF8);
        fastConverter.setSupportedMediaTypes(mediaTypeList);

        //4.convert添加到converters当中
        HttpMessageConverter<?> converter = fastConverter;
        return new HttpMessageConverters(converter);
    }*/
}

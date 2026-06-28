package com.leyou.config;

import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.profile.DefaultProfile;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 短信配置类
 */
@Configuration
public class SmsConfig {

    @Bean
    public IAcsClient iAcsClient(SmsProperties smsProps){
        DefaultProfile profile = DefaultProfile.getProfile(smsProps.getRegionID(), smsProps.getAccessKeyID(), smsProps.getAccessKeySecret());
        IAcsClient client = new DefaultAcsClient(profile);
        return client;
    }
}

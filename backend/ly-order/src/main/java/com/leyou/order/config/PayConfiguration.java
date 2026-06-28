package com.leyou.order.config;

import com.github.wxpay.sdk.PayConfig;
import com.github.wxpay.sdk.WXPay;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 支付配置类
 */
@Configuration
public class PayConfiguration {

    @Bean
    public WXPay wxPay(PayProperties payProps) throws Exception {
        PayConfig payConfig = new PayConfig();
        payConfig.setAppID(payProps.getAppId());
        payConfig.setMchID(payProps.getMchID());
        payConfig.setKey(payProps.getKey());
        return new WXPay(payConfig);
    }

}

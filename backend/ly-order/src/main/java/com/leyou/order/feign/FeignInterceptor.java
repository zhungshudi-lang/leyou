package com.leyou.order.feign;

import com.leyou.common.constants.LyConstants;
import com.leyou.order.scheduled.AppTokenScheduler;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 把新的请求头加入到Feign的请求头中
 */
@Component
public class FeignInterceptor implements RequestInterceptor{
    @Autowired
    private AppTokenScheduler appTokenScheduler;

    @Override
    public void apply(RequestTemplate requestTemplate) {
        //header: 往请求头中存入数据
        requestTemplate.header(LyConstants.APP_TOKEN_HEADER,appTokenScheduler.getAppToken());
    }
}

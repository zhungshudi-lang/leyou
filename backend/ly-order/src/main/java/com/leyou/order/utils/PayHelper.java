package com.leyou.order.utils;

import com.github.wxpay.sdk.WXPay;
import com.leyou.common.exception.pojo.ExceptionEnum;
import com.leyou.common.exception.pojo.LyException;
import com.leyou.order.config.PayProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * 支付工具类
 */
@Component
@Slf4j
public class PayHelper {

    @Autowired
    private WXPay wxPay;

    @Autowired
    private PayProperties payProps;

    /**
     * 获取支付链接的方法
     */
    public String getPayUrl(Long orderId,Long totalFee){
        // 请求参数：
        Map<String, String> data = new HashMap<String, String>();
        data.put("body", "乐优商城-订单支付");
        data.put("out_trade_no", orderId.toString());
        data.put("total_fee", totalFee.toString());
        data.put("spbill_create_ip", "123.12.12.123");
        data.put("notify_url", payProps.getNotifyUrl());
        data.put("trade_type", payProps.getPayType());  // 此处指定为扫码支付

        try {
            Map<String, String> resp = wxPay.unifiedOrder(data);

            //判断返回状态是否正确
            if(!resp.get("return_code").equals("SUCCESS") || !resp.get("result_code").equals("SUCCESS")){
                log.error("【获取微信支付二维码链接】获取失败");
                throw new LyException(ExceptionEnum.INSERT_OPERATION_FAIL);
            }

            log.info("【获取微信支付二维码链接】获取成功");
            //获取支付二维码链接
            return resp.get("code_url");
        } catch (Exception e) {
            e.printStackTrace();
            log.error("【获取微信支付二维码链接】获取失败");
            throw new LyException(ExceptionEnum.INSERT_OPERATION_FAIL);
        }
    }

}

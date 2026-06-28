package com.leyou.listener;

import com.leyou.common.constants.MQConstants;
import com.leyou.utils.SmsHelper;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * 短信监听类
 */
@Component
public class SmsListener {

    @Autowired
    private SmsHelper smsHelper;

    /**
     * 发送验证码短信
     */
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = MQConstants.Queue.SMS_VERIFY_CODE_QUEUE),
            exchange = @Exchange(name = MQConstants.Exchange.SMS_EXCHANGE_NAME,type = ExchangeTypes.TOPIC),
            key = MQConstants.RoutingKey.VERIFY_CODE_KEY
    ))
    public void sendCodeMsg(Map<String,String> msgMap){
        String phone = msgMap.get("phone");
        String code = msgMap.get("code");

        //调用阿里短信API，发送短信
        smsHelper.sendSms(phone,code);
    }

}

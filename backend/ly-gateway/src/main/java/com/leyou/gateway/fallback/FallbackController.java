package com.leyou.gateway.fallback;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 熔断降级处理类
 */
@RestController  //@Controller+@ResponseBody
public class FallbackController {

    /**
     * 降级处理方法
     */
    @RequestMapping("/fallback")
    public String fallback(){
        return "服务器很忙!!!";
    }


}

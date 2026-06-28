package com.leyou.client.auth;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 授权中心远程接口
 */
@FeignClient("auth-service")
public interface AuthClient {

    /**
     * 服务鉴权，获取服务token的方法
     */
    @GetMapping("/authorization")
    public String authorization(
            @RequestParam("serviceName") String serviceName,
            @RequestParam("secret")String secret);
}

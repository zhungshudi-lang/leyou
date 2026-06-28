package com.leyou.client.user;

import com.leyou.user.pojo.AddressDTO;
import com.leyou.user.pojo.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 用户远程接口
 */
@FeignClient("user-service")
public interface UserClient {

    /**
     * 校验用户名和密码是否正确
     */
    @GetMapping("/query")
    public User query(
            @RequestParam("username") String username,
            @RequestParam("password") String password);

    /**
     * 查询指定用户的收货地址
     */
    @GetMapping("/address")
    public AddressDTO findAddressById(
            @RequestParam("userId") Long userId,
            @RequestParam("id") Long id);
}

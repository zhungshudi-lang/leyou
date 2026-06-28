package com.leyou.auth;

import com.leyou.LyAuthApplication;
import com.leyou.auth.pojo.ApplicationInfo;
import com.leyou.auth.service.AuthService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/**
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes= LyAuthApplication.class)
public class AuthServiceTest {

    @Autowired
    private AuthService authService;


    @Test
    public void testcheckServiceNameAndPwd(){
        ApplicationInfo info = authService.checkServiceNameAndPwd("api-gateway", "api-gateway");
        System.out.println(info);
    }
}

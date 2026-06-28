package com.leyou.gateway;

import com.leyou.LyGatewayApplication;
import com.leyou.client.auth.AuthClient;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/**
 *
 */
@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = LyGatewayApplication.class)
public class AuthClientTest {
    @Autowired
    private AuthClient authClient;

    @Test
    public void testAuthorization(){
        String token =
                authClient.authorization("api-gateway","api-gateway");
        System.out.println(token);
    }
}

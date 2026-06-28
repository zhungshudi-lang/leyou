package com.leyou.item.interceptor;

import com.leyou.common.auth.JwtUtils;
import com.leyou.common.auth.pojo.AppInfo;
import com.leyou.common.auth.pojo.Payload;
import com.leyou.common.constants.LyConstants;
import com.leyou.item.config.JwtProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 服务token校验
 */
@Component
public class AppTokenInterceptor implements HandlerInterceptor{
    @Autowired
    private JwtProperties jwtProps;


    /**
     * 在控制器执行之前判断服务token
     * @param request
     * @param response
     * @param handler
     * @return
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        //1）取出服务token
        String appToken = request.getHeader(LyConstants.APP_TOKEN_HEADER);

        //2）校验服务token是否合法
        Payload<AppInfo> appInfoPayload = null;

        try {
            appInfoPayload = JwtUtils.getInfoFromToken(appToken, jwtProps.getPublicKey(), AppInfo.class);
        } catch (Exception e) {
            return false;
        }

        //3）从服务token取出targetList
        //3.1 取出targetList
        AppInfo appInfo = appInfoPayload.getInfo();
        List<String> targetList = appInfo.getTargetList();
        //3.2 取出当前服务名称
        String serviceName = jwtProps.getApp().getServiceName();
        //4）判断当前服务名称是否在targetList中
        if(!targetList.contains(serviceName)){
            return false;
        }

        //放行
        return true;
    }
}

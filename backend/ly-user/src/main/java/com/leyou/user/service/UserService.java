package com.leyou.user.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.leyou.common.constants.LyConstants;
import com.leyou.common.constants.MQConstants;
import com.leyou.common.exception.pojo.ExceptionEnum;
import com.leyou.common.exception.pojo.LyException;
import com.leyou.user.mapper.UserMapper;
import com.leyou.user.pojo.AddressDTO;
import com.leyou.user.pojo.User;
import org.apache.commons.lang.RandomStringUtils;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 用户Service
 */
@Service
@Transactional
public class UserService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private StringRedisTemplate redisTemplate;
    @Autowired
    private AmqpTemplate amqpTemplate;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public Boolean checkData(String data, Integer type) {
        User user = new User();
        switch (type){
            case 1:
                user.setUsername(data);
                break;
            case 2:
                user.setPhone(data);
                break;
             default:
                throw new LyException(ExceptionEnum.INVALID_PARAM_ERROR);
        }
        QueryWrapper<User> queryWrapper = Wrappers.query(user);
        return userMapper.selectCount(queryWrapper)==0;
    }

    public void sendCodeMsg(String phone) {
        //1）系统产生随机6位数字验证码
        String code = RandomStringUtils.randomNumeric(6);

        //2）把验证码保存redis中（有效期为3分钟）
        redisTemplate.opsForValue().set(LyConstants.REDIS_KEY_PRE+phone,code,4, TimeUnit.DAYS);

        //3）把手机号码和验证码一起发给MQ
        Map<String,String> msgMap = new HashMap<>();
        msgMap.put("phone",phone);
        msgMap.put("code",code);
        amqpTemplate.convertAndSend(
                MQConstants.Exchange.SMS_EXCHANGE_NAME,
                MQConstants.RoutingKey.VERIFY_CODE_KEY,
                msgMap);
    }

    public void register(User user, String code) {
        //1）获取用户输入的验证码
        //2）取出redis的验证码
        String dbCode = redisTemplate.opsForValue().get(LyConstants.REDIS_KEY_PRE+user.getPhone());

        //3）匹配验证码是否一致
        if(code==null || !dbCode.equals(code)){
            throw new LyException(ExceptionEnum.INVALID_VERIFY_CODE);
        }

        try {
            //4）如果验证码一致的话，给密码进行加密
            user.setPassword(passwordEncoder.encode(user.getPassword()));

            //5）把用户数据保存到用户表
            userMapper.insert(user);
        } catch (Exception e) {
            e.printStackTrace();
            throw new LyException(ExceptionEnum.INSERT_OPERATION_FAIL);
        }
    }

    public User query(String username, String password) {
        //1.判断用户名是否存在
        User user = new User();
        user.setUsername(username);
        QueryWrapper<User> query = Wrappers.query(user);
        User loginUser = userMapper.selectOne(query);

        if(loginUser==null){
            throw new LyException(ExceptionEnum.INVALID_USERNAME_PASSWORD);
        }

        //2.判断密码是否输入正确
        if(!passwordEncoder.matches(password,loginUser.getPassword())){
            throw new LyException(ExceptionEnum.INVALID_USERNAME_PASSWORD);
        }
        return loginUser;
    }

    public AddressDTO findAddressById(Long userId, Long id) {
        AddressDTO address = new AddressDTO();
        address.setId(1L);
        address.setStreet("珠吉路58号津安创业园一层黑马程序员");
        address.setCity("广州");
        address.setDistrict("天河区");
        address.setAddressee("小飞飞");
        address.setPhone("15800000000");
        address.setProvince("广东");
        address.setPostcode("510000");
        address.setIsDefault(true);
        return address;
    }
}

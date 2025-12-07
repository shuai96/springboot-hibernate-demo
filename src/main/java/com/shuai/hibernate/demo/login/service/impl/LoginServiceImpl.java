package com.shuai.hibernate.demo.login.service.impl;

import com.shuai.hibernate.demo.dao.UserDao;
import com.shuai.hibernate.demo.login.service.LoginService;
import com.shuai.hibernate.demo.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

@Service
@AllArgsConstructor
@Transactional
public class LoginServiceImpl implements LoginService {

    private final UserDao userDao;

    @Override
    public boolean authenticate(String username, String password) {
        // 这里直接委托给 DAO，后续可加入密码哈希、锁定策略、日志等
        User user = userDao.findByLoginName(username);
        if (ObjectUtils.isEmpty(user)) {
            return false; // 用户不存在
        }
        return password.equals(user.getPassword());
    }
}

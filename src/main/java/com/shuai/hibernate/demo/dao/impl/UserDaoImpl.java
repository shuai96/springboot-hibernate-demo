package com.shuai.hibernate.demo.dao.impl;

import com.shuai.hibernate.demo.base.BaseDao;
import com.shuai.hibernate.demo.dao.UserDao;
import com.shuai.hibernate.demo.entity.User;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDaoImpl extends BaseDao<User> implements UserDao {


    @Override
    public Long save(User user) {
        return super.save(user);
    }

    @Override
    public User findById(Long id) {
        return super.findById(User.class, id);
    }

    @Override
    public List<User> findAll() {
        String hql = "from User";
        Query<User> query = getCurrentSession().createQuery(hql, User.class);
        return query.list();
    }

    @Override
    public User findByUsername(String username) {
        String hql = "from User where username = :username";
        Query<User> query = getCurrentSession().createQuery(hql, User.class);
        query.setParameter("username", username);
        return query.uniqueResult();
    }

    @Override
    public void update(User user) {
        super.update(user);
    }

    @Override
    public void delete(User user) {
        super.delete(user);
    }

    @Override
    public User findByLoginName(String loginName) {
        Session session = getCurrentSession();
        Query<User> q = session.createQuery("from User where loginName = :loginName", User.class);
        q.setParameter("loginName", loginName);
        // 兼容更多 Hibernate 版本，使用 uniqueResult()
        return q.uniqueResult();

    }
}

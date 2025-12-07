package com.shuai.hibernate.demo.base;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 * DAO 层基类，封装 Hibernate Session 获取逻辑
 */
@Repository
public abstract class BaseDao<T> {

    @PersistenceContext
    protected EntityManager entityManager;

    protected Session getCurrentSession() {
        // 将 JPA EntityManager 转为 Hibernate Session
        return entityManager.unwrap(Session.class);
    }

    protected Long save(T entity) {
        Long id = (Long) (getCurrentSession().save(entity));
        return id;
    }

    protected T findById(Class<T> entity, Long id) {
        T result = (T) getCurrentSession().find(entity, id);
        return result;
    }


    protected void update(T entity) {
        getCurrentSession().update(entity);

    }

    protected void delete(T entity) {
        getCurrentSession().update(entity);

    }

}

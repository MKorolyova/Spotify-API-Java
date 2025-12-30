package org.example.HibernateORM.dao;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.example.HibernateORM.HibernateORM;
import org.example.HibernateORM.entity.User;
import org.hibernate.Session;

public class UserDAO extends AbstractDAO<User>{
    public UserDAO(){
        setClazz(User.class );
    }


    public User findOneByEmail(String userEmail){
        try (Session session = HibernateORM.getSessionFactory().openSession()) {
            CriteriaBuilder queryCriteriaBuilder = session.getCriteriaBuilder();
            CriteriaQuery<User> query = queryCriteriaBuilder.createQuery(User.class);
            Root<User> root = query.from(User.class);
            query.select(root).where(queryCriteriaBuilder.equal(root.get("userEmail"), userEmail));
            return session.createQuery(query).uniqueResult();
        } catch (Exception e) {
            throw e;
        }
    }
}


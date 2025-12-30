package org.example.HibernateORM.dao;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.example.HibernateORM.HibernateORM;
import org.example.HibernateORM.entity.Review;
import org.hibernate.Session;

import java.util.List;

public class ReviewDAO extends AbstractDAO<Review> {

    public ReviewDAO(){
        setClazz(Review.class );
    }

    public List<Review> findAllByTargetId(String targetId){
        try (Session session = HibernateORM.getSessionFactory().openSession()) {
            CriteriaBuilder queryCriteriaBuilder = session.getCriteriaBuilder();
            CriteriaQuery<Review> query = queryCriteriaBuilder.createQuery(Review.class);
            Root<Review> root = query.from(Review.class);
            query.select(root).where(queryCriteriaBuilder.equal(root.get("targetId"), targetId));
            return session.createQuery(query).getResultList();
        } catch (Exception e) {
            throw e;
        }
    }
}

package org.example.HibernateORM.dao;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.example.HibernateORM.HibernateORM;
import org.example.HibernateORM.entity.LikedSong;
import org.hibernate.Session;

import java.util.List;

public class LikedSongDAO extends AbstractDAO<LikedSong> {

    public LikedSongDAO(){
        setClazz(LikedSong.class );
    }

    public List<LikedSong> findAllByTargetId(Long targetId){
        try (Session session = HibernateORM.getSessionFactory().openSession()) {
            CriteriaBuilder queryCriteriaBuilder = session.getCriteriaBuilder();
            CriteriaQuery<LikedSong> query = queryCriteriaBuilder.createQuery(LikedSong.class);
            Root<LikedSong> root = query.from(LikedSong.class);
            query.select(root).where(queryCriteriaBuilder.equal(root.get("user").get("userId"), targetId));
            return session.createQuery(query).getResultList();
        } catch (Exception e) {
            throw e;
        }
    }
}
package com.jspiders.dao;

import com.jspiders.Enums.MovieStatus;
import com.jspiders.config.DBConfig;
import com.jspiders.entity.BaseEntity;
import com.jspiders.entity.MovieEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class MovieDao extends BaseEntity {
    public void addMovie(MovieEntity movieEntity) {
        System.out.println("Adding movie");
        Session session= DBConfig.getSession();
        Transaction transaction= session.beginTransaction();
        session.persist(movieEntity);
        transaction.commit();
        session.close();

    }

    public void getMovie(Long moviesId){
        System.out.println("finding movie by  id"+moviesId);
        Session session= DBConfig.getSession();
        //logics
        session.close();

    }

    public void updateMovie(Long moviesId){
        System.out.println("upadating movie by  id"+moviesId);
        Session session= DBConfig.getSession();
        //logics
        session.close();

    }
    public void deteleMovie(Long moviesId){
        System.out.println("deleting movie by  id"+moviesId);
        Session session= DBConfig.getSession();
        //logics
        session.close();

    }
    public void List <MovieEntity getMovieByStatus(MovieStatus status){
        System.out.println("getting movie by status");
        Session session= DBConfig.getSession();
        String selectUsersByStatus_HQL="FROM MovieEntity mov WHERE mov.status=:status";
        Query<MovieEntity> query = session.createQuery(selectUsersByStatus_HQL, MovieEntity.class);
        List<MovieEntity> resultList= query.getResultList();
        for(Movie mov:resultList){
            System.out.println(mov);
        }
        session.close();
    }

}

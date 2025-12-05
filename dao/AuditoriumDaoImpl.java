package com.jspiders.dao;

import com.jspiders.config.DBConfig;
import com.jspiders.entity.AuditroiumEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AuditoriumDaoImpl implements AuditoriumDao {
    @Override
    public void addAuditorium(AuditroiumEntity auditroiumEntity) {

        System.out.println("Adding git audi orium");
        Session session= DBConfig.getSession();
        Transaction transaction= session.beginTransaction();
        session.persist(auditroiumEntity);
        transaction.commit();
        session.close();
    }

    @Override
    public void getAuditorium() {

    }

    @Override
    public void updateAuditorium() {

    }

    @Override
    public void deleteAuditorium() {

    }
}

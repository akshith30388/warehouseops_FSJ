package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.wareops.entity.Supplier;
import com.klu.wareops.utility.HibernateUtil;

public class SupplierDAO {
    public void save(Supplier s) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(s);
        tx.commit();
        session.close();
    }
}

package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.wareops.entity.Warehouse;
import com.klu.wareops.utility.HibernateUtil;

public class WarehouseDAO {
    public void save(Warehouse w) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(w);
        tx.commit();
        s.close();
    }
}

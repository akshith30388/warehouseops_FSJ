package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.wareops.entity.Bin;
import com.klu.wareops.utility.HibernateUtil;

public class BinDAO {
    public void save(Bin b) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(b);
        tx.commit();
        s.close();
    }
}

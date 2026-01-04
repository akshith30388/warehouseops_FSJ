package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.wareops.entity.ReturnLog;
import com.klu.wareops.utility.HibernateUtil;

public class ReturnLogDAO {
    public void save(ReturnLog rl) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(rl);
        tx.commit();
        s.close();
    }
}

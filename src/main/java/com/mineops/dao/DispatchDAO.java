package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.wareops.entity.Dispatch;
import com.klu.wareops.utility.HibernateUtil;

public class DispatchDAO {
    public void save(Dispatch d) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(d);
        tx.commit();
        s.close();
    }
}

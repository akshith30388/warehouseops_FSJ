package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.wareops.entity.PurchaseItem;
import com.klu.wareops.utility.HibernateUtil;

public class PurchaseItemDAO {
    public void save(PurchaseItem pi) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(pi);
        tx.commit();
        s.close();
    }
}

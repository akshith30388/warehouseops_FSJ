package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.wareops.entity.PurchaseReceipt;
import com.klu.wareops.utility.HibernateUtil;

public class PurchaseReceiptDAO {
    public void save(PurchaseReceipt pr) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(pr);
        tx.commit();
        s.close();
    }
}

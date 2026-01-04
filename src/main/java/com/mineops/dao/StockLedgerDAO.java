package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.wareops.entity.StockLedger;
import com.klu.wareops.utility.HibernateUtil;

public class StockLedgerDAO {
    public void save(StockLedger sl) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(sl);
        tx.commit();
        s.close();
    }
}

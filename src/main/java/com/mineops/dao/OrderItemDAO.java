package com.mineops.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.wareops.entity.OrderItem;
import com.klu.wareops.utility.HibernateUtil;

public class OrderItemDAO {
    public void save(OrderItem oi) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.save(oi);
        tx.commit();
        s.close();
    }
}

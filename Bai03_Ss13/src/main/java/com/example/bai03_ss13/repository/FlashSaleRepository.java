package com.example.bai03_ss13.repository;

import com.example.bai03_ss13.model.FlashSaleOrder;
import com.example.bai03_ss13.model.FlashSaleProduct;
import org.hibernate.LockMode;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

@Repository
public class FlashSaleRepository {

    private final SessionFactory sessionFactory;

    public FlashSaleRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public FlashSaleProduct findProductByIdForUpdate(Long productId) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(FlashSaleProduct.class, productId, LockMode.PESSIMISTIC_WRITE);
    }

    public FlashSaleOrder saveOrder(FlashSaleOrder order) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(order);
        return order;
    }
}


package Dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

import Entity.Deliverboy;
import Entity.Order;
import Entity.Product;


@Repository
public class OrderDao {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    public List<Product> getAllProduct() {
        return getSession()
                .createQuery("FROM Product", Product.class)
                .list(); // Fix: Corrected query from "Customer" to "Order"
    }

    public List<Deliverboy> getAllDeliveyboys() {
        return getSession()
                .createQuery("FROM Deliverboy", Deliverboy.class)
                .list(); // Fix: Corrected entity name spelling from "Deliveyboy"
    }
}

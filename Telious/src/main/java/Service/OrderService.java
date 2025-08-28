package Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import Dao.OrderDao;
import Entity.Deliverboy;
import Entity.Order;
import Entity.Product;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class OrderService {

    @Autowired
    private OrderDao dao;

    public List<Product> getAllProduct() {
        return dao.getAllProduct();
    }

    public List<Deliverboy> getAllDeliveyboys() {
        return dao.getAllDeliveyboys();
    }
}

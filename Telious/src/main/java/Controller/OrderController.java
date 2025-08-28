package Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import Entity.Deliverboy;
import Entity.Order;
import Entity.Product;
import Service.OrderService;

@Controller
public class OrderController {

    @Autowired
    private OrderService service;

    @GetMapping("/orderForm")
    public String showOrderForm(Model model) {
        model.addAttribute("deliveryboys", service.getAllDeliveyboys());
        model.addAttribute("products", service.getAllProduct()); // Add this
        return "orderForm";
    }

}	

package es.codeurjc.practicaweb_vscode.controllers;

import es.codeurjc.practicaweb_vscode.models.Order;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private Map<Long, Order> orders = new HashMap<>();
    private long nextId = 1;

    @GetMapping
    public Collection<Order> getAllOrders() {
        return orders.values();
    }

    @GetMapping("/{id}")
    public Order getOrder(@PathVariable Long id) {
        return orders.get(id);
    }

    @PostMapping
    public Order addOrder(@RequestBody Order order) {
        order.setId(nextId++);
        orders.put(order.getId(), order);
        return order;
    }

    @PutMapping("/{id}")
    public Order updateOrder(@PathVariable Long id, @RequestBody Order order) {
        order.setId(id);
        orders.put(id, order);
        return order;
    }

    @PatchMapping("/{id}")
    public Order patchOrder(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        Order order = orders.get(id);
        if (order != null) {
            updates.forEach((key, value) -> {
                switch (key) {
                    case "customerId":
                        order.setCustomerId(((Number) value).longValue());
                        break;
                    case "productId":
                        order.setProductId(((Number) value).longValue());
                        break;
                    case "quantity":
                        order.setQuantity(((Number) value).intValue());
                        break;
                }
            });
        }
        return order;
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Long id) {
        orders.remove(id);
    }
}

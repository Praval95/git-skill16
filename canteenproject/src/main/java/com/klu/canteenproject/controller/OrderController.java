package com.klu.canteenproject.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private List<Order> orders = new ArrayList<>();
    private int idCounter = 500;

    // PLACE ORDER
    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody Order o) {
        o.setId(++idCounter);
        o.setStatus("NEW");
        orders.add(o);
        return new ResponseEntity<>(o, HttpStatus.CREATED);
    }

    // GET ALL ORDERS
    @GetMapping
    public List<Order> getAll(@RequestParam(required = false) String status) {
        if (status == null) return orders;

        List<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (o.getStatus().equalsIgnoreCase(status)) {
                result.add(o);
            }
        }
        return result;
    }

    // GET ORDER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        for (Order o : orders) {
            if (o.getId() == id) {
                return ResponseEntity.ok(o);
            }
        }
        return ResponseEntity.status(404).body("Order not found");
    }

    // UPDATE ORDER
    @PutMapping("/{id}")
    public ResponseEntity<?> updateOrder(@PathVariable int id,
                                         @RequestBody Order newOrder) {
        for (Order o : orders) {
            if (o.getId() == id) {
                o.setItems(newOrder.getItems());
                o.setTotalAmount(newOrder.getTotalAmount());
                o.setStatus(newOrder.getStatus());
                return ResponseEntity.ok(o);
            }
        }
        return ResponseEntity.status(404).body("Order not found");
    }

    // DELETE / CANCEL ORDER
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable int id) {
        Iterator<Order> it = orders.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == id) {
                it.remove();
                return ResponseEntity.ok("Order cancelled successfully");
            }
        }
        return ResponseEntity.status(404).body("Order not found");
    }

    // SEARCH
    @GetMapping("/search")
    public List<Order> search(
            @RequestParam(required = false) String studentName,
            @RequestParam(required = false) String status) {

        List<Order> result = new ArrayList<>();

        for (Order o : orders) {
            boolean matchStudent =
                    (studentName == null || o.getStudentName().toLowerCase()
                            .contains(studentName.toLowerCase()));
            boolean matchStatus =
                    (status == null || o.getStatus().equalsIgnoreCase(status));

            if (matchStudent && matchStatus) {
                result.add(o);
            }
        }
        return result;
    }
}

/* ===== MODEL CLASS ===== */
class Order {

    private int id;
    private String studentName;
    private String items;
    private double totalAmount;
    private String status; // NEW, PREPARING, READY, DELIVERED, CANCELED

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getItems() { return items; }
    public void setItems(String items) { this.items = items; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

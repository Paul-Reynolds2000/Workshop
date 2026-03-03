package se.lexicon.workshop.entities;

import jakarta.persistence.*;

import java.math.BigDecimal;

public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer quantity;
    @Column(name = "price" ,nullable = false)
    private BigDecimal priceAtPurchase;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;
}

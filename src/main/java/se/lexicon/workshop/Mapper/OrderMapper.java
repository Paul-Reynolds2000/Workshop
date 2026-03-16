package se.lexicon.workshop.Mapper;


import org.springframework.stereotype.Component;
import se.lexicon.workshop.DTOs.OrderRequest;
import se.lexicon.workshop.DTOs.OrderResponse;
import se.lexicon.workshop.entities.Customer;
import se.lexicon.workshop.entities.Order;
import se.lexicon.workshop.entities.OrderItem;
import se.lexicon.workshop.entities.OrderStatus;


import java.time.Instant;
import java.util.List;


@Component
public class OrderMapper {

    public Order toEntity (OrderRequest orderRequest, Customer customer, List<OrderItem> orderItems) {

       Order order = new Order();
       order.setCustomer(customer);
       order.setOrderStatus(OrderStatus.CREATED);
       order.setOrderItems(orderItems);
       orderItems.forEach(i-> i.setOrder(order));
       order.setOrderDate(Instant.now());
       return order;

    }


    public OrderResponse toResponse (Order order) {
        List<OrderResponse.OrderItemResponse> orderItems = order.getItems().stream()
                .map(i -> new OrderResponse.OrderItemResponse(i.getId(), i.getQuantity(), i.getPriceAtPurchase(), i.getProduct().getId()))
                .toList();

                return new OrderResponse(

                        order.getId(),
                        order.getCustomer().getId(),
                        order.getOrderStatus(),
                        orderItems
                );

    }



}










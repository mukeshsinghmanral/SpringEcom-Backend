package org.manral.springecom.service;


import org.manral.springecom.Repository.OrderRepository;
import org.manral.springecom.model.Order;
import org.manral.springecom.model.OrderItem;
import org.manral.springecom.model.Product;
import org.manral.springecom.model.dto.OrderItemRequest;
import org.manral.springecom.model.dto.OrderItemResponse;
import org.manral.springecom.model.dto.OrderRequest;
import org.manral.springecom.model.dto.OrderResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

        @Autowired
        ProductService productService;

        @Autowired
        OrderRepository orderRepository;

    public OrderResponse placeOrder(OrderRequest orderRequest) {
        Order order = Order.builder()
                .orderId(UUID.randomUUID().toString())
                .email(orderRequest.email())
                .customerName(orderRequest.customerName())
                .status("Placed")
                .orderDate(LocalDate.now())
                .build();

        List<OrderItem> items= new ArrayList<>();
        for (OrderItemRequest item : orderRequest.items()){
            Product product = productService.getProduct(item.productId());
           OrderItem orderItem=OrderItem.builder()
                    .product(product)
                    .quantity(item.quantity())
                    .totalPrice(product.getPrice())
                    .order(order)
                    .build();

           items.add(orderItem);
        }
        order.setItem(items);

       Order  ordersaved= orderRepository.save(order);

        List<OrderItemResponse> responseItem= new ArrayList<>();
        for(OrderItem item : ordersaved.getItem()){
            OrderItemResponse orderItemResponse=OrderItemResponse.builder()
                    .productName(item.getProduct().getName())
                    .quantity(item.getQuantity())
                    .totalPrice(item.getTotalPrice())
                    .build();
            responseItem.add(orderItemResponse);
        }

       return OrderResponse.builder()
               .orderId(ordersaved.getOrderId())
               .customerName(ordersaved.getCustomerName())
               .email(ordersaved.getEmail())
               .status(ordersaved.getStatus())
               .orderDate(ordersaved.getOrderDate())
               .items(responseItem)
               .build();

    }

    public List<OrderResponse> getAllOrders() {

        List<Order> orders= orderRepository.findAll();

        List<OrderResponse> ordersResponse= new ArrayList<>();

        for(Order order : orders){
            List<OrderItemResponse> itemsResponse= new ArrayList<>();
            for(OrderItem orderitem: order.getItem()){

                OrderItemResponse itemResponse= OrderItemResponse.builder()
                        .productName(orderitem.getProduct().getName())
                        .quantity(orderitem.getQuantity())
                        .totalPrice(orderitem.getTotalPrice())
                        .build();

                itemsResponse.add(itemResponse);

            }

            OrderResponse orderResponse= OrderResponse.builder()
                    .orderId(order.getOrderId())
                    .customerName(order.getCustomerName())
                    .email(order.getEmail())
                    .status(order.getStatus())
                    .orderDate(order.getOrderDate())
                    .items(itemsResponse)
                    .build();
                ordersResponse.add(orderResponse);

        }
        return ordersResponse;
    }
}

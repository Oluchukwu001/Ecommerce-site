package oluGod.Ecommerce.app.service.order;

import oluGod.Ecommerce.app.model.Order;

import java.util.List;

public interface IOrder {
    Order createOrder(Long userId,Long cartId);
    Order orderHistory(Long userId,Long orderId);
    List<Order> orderList();
}

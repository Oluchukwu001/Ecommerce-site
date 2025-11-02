package oluGod.Ecommerce.app.service.orderItem;

import oluGod.Ecommerce.app.model.OrderItem;

import java.util.List;

public interface IOrderItem {
    OrderItem getOrderItem(Long orderItemId);
    List<OrderItem> allOrderItem();

}

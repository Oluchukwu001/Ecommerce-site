package oluGod.Ecommerce.app.service.orderItem;

import lombok.RequiredArgsConstructor;
import oluGod.Ecommerce.app.model.CartItem;
import oluGod.Ecommerce.app.model.OrderItem;
import oluGod.Ecommerce.app.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderItemService implements IOrderItem {
    private final CartRepository cartRepository;

    @Override
    public OrderItem getOrderItem(Long orderItemId) {
        return null;
    }

    @Override
    public List<OrderItem> allOrderItem() {
        return List.of();
    }
}

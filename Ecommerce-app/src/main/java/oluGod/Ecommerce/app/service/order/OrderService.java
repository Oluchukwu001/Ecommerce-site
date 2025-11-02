package oluGod.Ecommerce.app.service.order;

import lombok.RequiredArgsConstructor;
import oluGod.Ecommerce.app.enums.OrderStatus;
import oluGod.Ecommerce.app.exceptions.NotFoundException;
import oluGod.Ecommerce.app.exceptions.ResourceNotFoundException;
import oluGod.Ecommerce.app.model.*;
import oluGod.Ecommerce.app.repository.CartRepository;
import oluGod.Ecommerce.app.repository.OrderRepository;
import oluGod.Ecommerce.app.repository.UserRepository;
import oluGod.Ecommerce.app.service.cart.CartService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService implements IOrder{
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final CartService cartService;
    @Override
    public Order createOrder(Long userId, Long cartId) {
        User user =userRepository.findById(userId)
                .orElseThrow(()-> new ResourceNotFoundException("user not found"));
        Cart cart=cartRepository.findById(cartId)
                .orElseThrow(()-> new NotFoundException("cart not found"));
        if(cart.getCartItemList().isEmpty()){
            throw new NotFoundException("cart is empty can't order");
        }

        List<CartItem> cartItemList=cart.getCartItemList();
        Order order=new Order();
        order.setOrderItemList(new ArrayList<>());
        double totalAmount=0.0;
        for (CartItem cartItem:cartItemList){
           OrderItem orderItem=createOrderItem(cartItem);
            orderItem.setOrder(order);
            order.getOrderItemList().add(orderItem);
            totalAmount+=cartItem.getPrice()*cartItem.getQuantity();
        }

        order.setUser(user);
        order.setTotalPayment(totalAmount);
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());
        Order savedOrder=orderRepository.save(order);
        cartService.clearCart(userId);
        return savedOrder;
    }

    @Override
    public Order orderHistory(Long userId, Long orderId) {
        User user =userRepository.findById(userId)
                .orElseThrow(()->new NotFoundException("User not found"));
        Order order=orderRepository.findById(orderId)
                .orElseThrow(()->new NotFoundException("Order not found"));
       if(!order.getUser().getUserId().equals(userId)){
           throw new ResourceNotFoundException("Order doesn't belong to user");
       }
        return order;
    }



    @Override
    public List<Order> orderList() {
        return orderRepository.findAll();
    }

    private OrderItem createOrderItem(CartItem cartItem){
        OrderItem orderItem=new OrderItem();
        orderItem.setPrice(cartItem.getPrice());
        orderItem.setQuantity(cartItem.getQuantity());
        orderItem.setCreatedAt(LocalDateTime.now());
        orderItem.setProductId(cartItem.getProduct().getProductId());
        return orderItem;

    }



    
}

package oluGod.Ecommerce.app.service.cart;

import oluGod.Ecommerce.app.Request.QuantityRequest;
import oluGod.Ecommerce.app.model.Cart;
import oluGod.Ecommerce.app.model.CartItem;

import java.util.List;

public interface ICartService {
    Cart addToCart(Long userId, Long productId, int quantity);
    void removeFromCart(Long cartItemId,Long userId);
    Cart clearCart(Long userId);
    Cart findCartById(Long cartId);
    Cart increaseORDecreaseCartItem(Long cartItemId,int quantity);
    void deleteCartItem(Long cartItemId);
    CartItem getCartItem(Long cartItemId);
    List<CartItem> getAllCartItem();
    CartItem createCartItem (Long productId,int quantity,Long cartId);
    CartItem editCartItem(Long cartItemId, int quantity);



}

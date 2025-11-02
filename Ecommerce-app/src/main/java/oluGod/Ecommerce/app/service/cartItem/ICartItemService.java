package oluGod.Ecommerce.app.service.cartItem;

import oluGod.Ecommerce.app.model.CartItem;

import java.util.List;

public interface ICartItemService {
    CartItem createCartItem (Long productId,int quantity,Long cartId);
    CartItem editCartItem(Long cartItemId, int quantity);
    void deleteCartItem(Long cartItemId);
    CartItem getCartItemById(Long cartItemId);
    List<CartItem> getAllCartItem();
}

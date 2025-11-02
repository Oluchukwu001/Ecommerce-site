package oluGod.Ecommerce.app.service.cart;

import lombok.RequiredArgsConstructor;
import oluGod.Ecommerce.app.Request.QuantityRequest;
import oluGod.Ecommerce.app.exceptions.NotFoundException;
import oluGod.Ecommerce.app.exceptions.ResourceNotFoundException;
import oluGod.Ecommerce.app.model.Cart;
import oluGod.Ecommerce.app.model.CartItem;
import oluGod.Ecommerce.app.model.Product;
import oluGod.Ecommerce.app.model.User;
import oluGod.Ecommerce.app.repository.CartItemRepository;
import oluGod.Ecommerce.app.repository.CartRepository;
import oluGod.Ecommerce.app.repository.ProductRepo;
import oluGod.Ecommerce.app.repository.UserRepository;
import oluGod.Ecommerce.app.service.ProductService;
import oluGod.Ecommerce.app.service.UserService;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CartService implements ICartService{
    private final CartRepository cartRepository;
    private final ProductService productService;
    private final UserService userService;

    private final CartItemRepository cartItemRepository;

    @Override
    public Cart addToCart(Long userId,Long productId,  int quantity) {
        Product product=productService.getProduct(productId);
        Cart cart=userService.findUserById(userId).getCart();
        if(product.getTotalInStock()<quantity){
            throw new RuntimeException("not enough in stock");
        }

        CartItem existingCartItem=cart.getCartItemList().stream()
                .filter(pro-> Objects.equals(pro.getProduct().getProductId(), productId))
                .findFirst().orElse(null);

        if(existingCartItem!=null){
           int newQuantity=existingCartItem.getQuantity()+quantity;
           existingCartItem.setQuantity(newQuantity);
           existingCartItem.setPrice(existingCartItem.getPrice()* newQuantity);
        }
        CartItem  cartItem=createCartItem(productId,quantity,cart.getCartId());
        cart.getCartItemList().add(cartItem);
        product.setTotalInStock(product.getTotalInStock()-quantity);
        productService.saveProduct(product);
        Double total= cart.getCartItemList().stream()
                .mapToDouble(CartItem::getPrice).sum();
        cart.setTotalPrice(total);
        return cartRepository.save(cart);
    }

    @Override
    public void removeFromCart(Long cartItemId,Long userId) {
        Cart cart=userService.findUserById(userId).getCart();
        if(cart==null){
            throw new NotFoundException("cart not found for user with "+ userId);
        }
        boolean remove=cart.getCartItemList()
                .removeIf(cartItem ->
                        cartItem.getCartItemId().equals(cartItemId));

        if (!remove){
            throw new NotFoundException("cartItem with ID "+cartItemId+" not found in user's cart");
        }

        deleteCartItem(cartItemId);

        double total=cart.getCartItemList()
                .stream().mapToDouble(item->item.getPrice().doubleValue()*item.getQuantity())
                .sum();
        cart.setTotalPrice(total);
        cartRepository.save(cart);
    }

    @Override
    public Cart clearCart(Long userId) {
        Cart cart=userService.findUserById(userId).getCart();
        if(cart==null){
            throw new NotFoundException("cart not found for userID" + userId);
        }
        cart.getCartItemList().clear();
        cart.setTotalPrice(0.0);
        return cartRepository.save(cart);
    }

    @Override
    public Cart findCartById(Long cartId) {
        return cartRepository.findById(cartId).orElseThrow((()->new RuntimeException("cart Not found")));
    }

    @Override
    public Cart increaseORDecreaseCartItem(Long cartItemId, int quantity) {
       CartItem cartItem=editCartItem(cartItemId,quantity);
        return cartItem.getCart();
    }

    @Override
    public void deleteCartItem(Long cartItemId) {
        CartItem cartItem=cartItemRepository.findById(cartItemId)
                .orElseThrow(
                        ()->new ResourceNotFoundException("cartItem not found"));
        Cart cart=cartItem.getCart();
        if(cart!=null){
            cart.getCartItemList().remove(cartItem);
        }
        cartItemRepository.delete(cartItem);
    }

    @Override
    public CartItem getCartItem(Long cartItemId) {
        return cartItemRepository.findById(cartItemId).orElseThrow(()->new ResourceNotFoundException("cartItem not found"));
    }

    @Override
    public List<CartItem> getAllCartItem() {
        return cartItemRepository.findAll();
    }

    @Override
    public CartItem createCartItem(Long productId, int quantity, Long cartId) {
        Product product=productService.getProduct(productId);
        Cart cart=cartRepository.findById(cartId).orElseThrow(()-> new ResourceNotFoundException("cart not found"));
        CartItem cartItem=new CartItem();
        cartItem.setCart(cart);
        cartItem.setPrice(quantity*product.getPrice());
        cartItem.setProduct(product);
        cart.getCartItemList().add(cartItem);
        cartRepository.save(cart);
        return cartItemRepository.save(cartItem);
    }

    @Override
    public CartItem editCartItem(Long cartItemId, int quantity) {
        CartItem cartItem=getCartItem(cartItemId);
        Product product=cartItem.getProduct();
        if(product.getTotalInStock()<quantity){
            throw new RuntimeException("not enough in stock");
        }
        cartItem.setQuantity(quantity);
        cartItem.setPrice(product.getPrice()*quantity);
        return cartItemRepository.save(cartItem);
    }




}

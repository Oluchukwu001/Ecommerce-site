//package oluGod.Ecommerce.app.service.cartItem;
//
//import jakarta.transaction.Transactional;
//import lombok.RequiredArgsConstructor;
//import oluGod.Ecommerce.app.exceptions.ResourceNotFoundException;
//import oluGod.Ecommerce.app.model.Cart;
//import oluGod.Ecommerce.app.model.CartItem;
//import oluGod.Ecommerce.app.model.Product;
//import oluGod.Ecommerce.app.repository.CartItemRepository;
//import oluGod.Ecommerce.app.repository.CartRepository;
//import oluGod.Ecommerce.app.service.ProductService;
//import oluGod.Ecommerce.app.service.cart.CartService;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class CartItemService implements ICartItemService{
//
//    private final ProductService productService;
//    private final CartItemService cartItemService;
//    private final CartItemRepository cartItemRepository;
//    private final CartRepository  cartRepository;
//    @Override
//    public CartItem createCartItem(Long productId, int quantity, Long cartId) {
//        Product product=productService.getProduct(productId);
//        Cart cart=cartRepository.findById(cartId).orElseThrow(()-> new ResourceNotFoundException("cart not found"));
//        CartItem cartItem=new CartItem();
//        cartItem.setCart(cart);
//        cartItem.setPrice(quantity*product.getPrice());
//        cartItem.setProduct(product);
//        cart.getCartItemList().add(cartItem);
//        cartRepository.save(cart);
//        return cartItemRepository.save(cartItem);
//    }
//
//    @Override
//    public CartItem editCartItem(Long cartItemId, int quantity) {
//
//        CartItem cartItem=cartItemService.getCartItemById(cartItemId);
//        Product product=cartItem.getProduct();
//        if(product.getTotalInStock()<quantity){
//            throw new RuntimeException("not enough in stock");
//        }
//        cartItem.setQuantity(quantity);
//        cartItem.setPrice(product.getPrice()*quantity);
//        return cartItemRepository.save(cartItem);
//    }
//    @Transactional
//    @Override
//    public void deleteCartItem(Long cartItemId) {
//        CartItem cartItem=cartItemRepository.findById(cartItemId)
//                .orElseThrow(
//                        ()->new ResourceNotFoundException("cartItem not found"));
//        Cart cart=cartItem.getCart();
//        if(cart!=null){
//            cart.getCartItemList().remove(cartItem);
//        }
//        cartItemRepository.delete(cartItem);
//    }
//
//    @Override
//    public CartItem getCartItemById(Long cartItemId) {
//        return cartItemRepository.findById(cartItemId).orElseThrow(()->new ResourceNotFoundException("cartItem not found"));
//    }
//
//    @Override
//    public List<CartItem> getAllCartItem() {
//        return cartItemRepository.findAll();
//    }
//}

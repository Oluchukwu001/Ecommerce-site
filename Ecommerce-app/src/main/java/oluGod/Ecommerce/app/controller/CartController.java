package oluGod.Ecommerce.app.controller;

import lombok.RequiredArgsConstructor;
import oluGod.Ecommerce.app.Request.QuantityRequest;
import oluGod.Ecommerce.app.Response.ApiResponse;
import oluGod.Ecommerce.app.exceptions.NotFoundException;
import oluGod.Ecommerce.app.exceptions.ResourceNotFoundException;
import oluGod.Ecommerce.app.model.CartItem;
import oluGod.Ecommerce.app.service.cart.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("${api.prefix}/carts")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @PostMapping("/cart/{userId}/{productId}/addToCart")
    public ResponseEntity<ApiResponse> addToCart(@PathVariable Long userId,@PathVariable Long productId,@RequestBody QuantityRequest quantity){
        try {
            cartService.addToCart(userId,productId,quantity.getQuantity());
            return ResponseEntity.ok(new ApiResponse("cart updated",null));
        }catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(e.getMessage(),HttpStatus.BAD_REQUEST));
        }catch (ResourceNotFoundException e){
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(), NOT_FOUND));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR));
        }
    }

    @DeleteMapping("/cart/{userId}/{cartItemId}/remove")
    public ResponseEntity<ApiResponse> removeFromCart(@PathVariable Long userId,@PathVariable Long cartItemId){
        try {
            cartService.removeFromCart(cartItemId,userId);
            return ResponseEntity.ok(new ApiResponse("removed from cart",null));
        } catch (NotFoundException e){
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),NOT_FOUND));
        }catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage(),INTERNAL_SERVER_ERROR));
        }
    }


    @PutMapping(" /cart/{cartItemId}/increaseORDecrease")
    public ResponseEntity<ApiResponse> increaseCartItem(@PathVariable Long cartItemId,@RequestBody QuantityRequest request){
        try {
            cartService.increaseORDecreaseCartItem(cartItemId, request.getQuantity());
            return ResponseEntity.ok(new ApiResponse("cart Updated",null));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(e.getMessage(),BAD_REQUEST));
        } catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage(),INTERNAL_SERVER_ERROR));
        }
    }


    @DeleteMapping("/cart/{userId}/clear")
    public ResponseEntity<ApiResponse> clearCart(@PathVariable Long userId){
        try {
            cartService.clearCart(userId);
            return ResponseEntity.ok(new ApiResponse("cartItems on purchase",null));
        } catch (NotFoundException e) {
           return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),NOT_FOUND));
        }
    }

    @GetMapping("/cart/{cartItem}/cartItem")
    public ResponseEntity<ApiResponse> getCartItemById(@PathVariable Long cartItemId){
        try {
            CartItem cartItem=cartService.getCartItem(cartItemId);
            return ResponseEntity.ok(new ApiResponse("found",cartItem));
        }catch (ResourceNotFoundException e){
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),NOT_FOUND));
        }catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage(),INTERNAL_SERVER_ERROR));
        }
    }

    @GetMapping("cart/all")
    public ResponseEntity<ApiResponse> getAllCartItem(){
        try {
            List<CartItem> cartItem=cartService.getAllCartItem();
//            if (!cartItem.isEmpty())
            return ResponseEntity.ok(new ApiResponse("found",cartItem));
        } catch (Exception e) {
           return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage(),INTERNAL_SERVER_ERROR));
        }
    }
}

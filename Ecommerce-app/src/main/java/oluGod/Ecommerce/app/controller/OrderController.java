package oluGod.Ecommerce.app.controller;

import lombok.RequiredArgsConstructor;
import oluGod.Ecommerce.app.Response.ApiResponse;
import oluGod.Ecommerce.app.exceptions.NotFoundException;
import oluGod.Ecommerce.app.exceptions.ResourceNotFoundException;
import oluGod.Ecommerce.app.model.Order;
import oluGod.Ecommerce.app.service.order.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("${api.prefix}/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/order/{userId}/{cartId}/create")
    public ResponseEntity<ApiResponse> createOrder(@PathVariable Long userId, @PathVariable Long cartId){
        try {
            Order order=orderService.createOrder(userId, cartId);
            return ResponseEntity.ok(new ApiResponse("order",order));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),NOT_FOUND));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(BAD_REQUEST).body(new ApiResponse(e.getMessage(),BAD_REQUEST));
        }
        catch (Exception e) {
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage(),INTERNAL_SERVER_ERROR));
        }
    }

    @GetMapping("/order/{userId}/{orderId}/order")
    public ResponseEntity<ApiResponse> getOrder(@PathVariable Long userId,@PathVariable Long orderId){
        try {
            Order order=orderService.orderHistory(userId, orderId);
            return ResponseEntity.ok(new ApiResponse("Order",order));
        } catch (NotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),NOT_FOUND));
        }catch (IllegalArgumentException e){
            return ResponseEntity.status(BAD_REQUEST).body(new ApiResponse(e.getMessage(),BAD_REQUEST));
        }catch (Exception e){
            return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage(),INTERNAL_SERVER_ERROR));
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse> allOrderList(){
        return ResponseEntity.ok(new ApiResponse("order list",orderService.orderList()));
    }

}

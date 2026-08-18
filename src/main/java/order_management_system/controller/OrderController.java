// package order_management_system.controller;

// import jakarta.validation.Valid;
// import order_management_system.dto.CreateOrderRequest;
// import order_management_system.dto.OrderResponse;
// import order_management_system.service.OrderService;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;
// import order_management_system.dto.UpdateOrderStatusRequest;

// import java.util.List;

// @RestController
// @RequestMapping("/orders")
// public class OrderController {

//     private final OrderService orderService;

//     public OrderController(OrderService orderService) {
//         this.orderService = orderService;
//     }

//     @PostMapping
//     public ResponseEntity<OrderResponse> createOrder(
//             @Valid @RequestBody CreateOrderRequest request) {

//         OrderResponse createdOrder = orderService.createOrder(request);

//         return new ResponseEntity<>(createdOrder, HttpStatus.CREATED);
//     }

//     @GetMapping
//     public ResponseEntity<List<OrderResponse>> getAllOrders() {

//         return ResponseEntity.ok(orderService.getAllOrders());
//     }

//     @GetMapping("/number/{orderNumber}")
//     public ResponseEntity<OrderResponse> getOrderByOrderNumber(
//             @PathVariable String orderNumber) {

//         OrderResponse order = orderService.getOrderByOrderNumber(orderNumber);

//         if (order == null) {
//             return ResponseEntity.notFound().build();
//         }

//         return ResponseEntity.ok(order);
//     }
//     @PutMapping("/number/{orderNumber}/status")
// public ResponseEntity<OrderResponse> updateOrderStatus(
//         @PathVariable String orderNumber,
//         @Valid @RequestBody UpdateOrderStatusRequest request) {

//     OrderResponse updatedOrder =
//             orderService.updateOrderStatus(orderNumber, request);

//     return ResponseEntity.ok(updatedOrder);
// }
// @DeleteMapping("/{id}")
// public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {

//     orderService.deleteOrder(id);

//     return ResponseEntity.noContent().build();
// }
// }
package order_management_system.controller;

import jakarta.validation.Valid;
import order_management_system.dto.CreateOrderRequest;
import order_management_system.dto.OrderResponse;
import order_management_system.dto.UpdateOrderStatusRequest;
import order_management_system.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody CreateOrderRequest request) {

        OrderResponse createdOrder = orderService.createOrder(request);

        return new ResponseEntity<>(createdOrder, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders() {

        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/number/{orderNumber}")
    public ResponseEntity<OrderResponse> getOrderByOrderNumber(
            @PathVariable String orderNumber) {

        OrderResponse order =
                orderService.getOrderByOrderNumber(orderNumber);

        if (order == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(order);
    }

    @PutMapping("/number/{orderNumber}/status")
    public ResponseEntity<OrderResponse> updateOrderStatus(
            @PathVariable String orderNumber,
            @Valid @RequestBody UpdateOrderStatusRequest request) {

        OrderResponse updatedOrder =
                orderService.updateOrderStatus(orderNumber, request);

        return ResponseEntity.ok(updatedOrder);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {

        orderService.deleteOrder(id);

        return ResponseEntity.noContent().build();
    }
}
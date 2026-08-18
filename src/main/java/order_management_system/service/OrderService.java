// package order_management_system.service;
// import order_management_system.exception.DuplicateOrderException;
// import order_management_system.dto.CreateOrderRequest;
// import order_management_system.dto.OrderResponse;
// import order_management_system.entity.Order;
// import order_management_system.entity.User;
// import order_management_system.repository.OrderRepository;
// import order_management_system.repository.UserRepository;
// import org.springframework.stereotype.Service;
// import order_management_system.exception.UserNotFoundException;
// import order_management_system.dto.UpdateOrderStatusRequest;
// import order_management_system.exception.OrderNotFoundException;
// import java.util.List;

// @Service
// public class OrderService {

//     private final OrderRepository orderRepository;
//     private final UserRepository userRepository;

//     public OrderService(
//             OrderRepository orderRepository,
//             UserRepository userRepository) {
//         this.orderRepository = orderRepository;
//         this.userRepository = userRepository;
//     }

//     public OrderResponse createOrder(CreateOrderRequest request) {

//         // if (orderRepository.existsByOrderNumber(request.getOrderNumber())) {
//         //     throw new RuntimeException("Order number already exists");
//         // }
//         if (orderRepository.existsByOrderNumber(request.getOrderNumber())) {
//     throw new DuplicateOrderException("Order number already exists");
// }

//         // User user = userRepository.findById(request.getUserId())
//         //         .orElseThrow(() -> new RuntimeException("User not found"));

//         User user = userRepository.findById(request.getUserId())
//         .orElseThrow(() ->
//                 new UserNotFoundException(
//                         "User not found with ID: " + request.getUserId()
//                 )
//         );

//         Order order = new Order(
//                 request.getOrderNumber(),
//                 request.getProductName(),
//                 request.getQuantity(),
//                 request.getPrice(),
//                 request.getStatus(),
//                 user
//         );

//         Order savedOrder = orderRepository.save(order);

//         return new OrderResponse(
//                 savedOrder.getId(),
//                 savedOrder.getOrderNumber(),
//                 savedOrder.getProductName(),
//                 savedOrder.getQuantity(),
//                 savedOrder.getPrice(),
//                 savedOrder.getStatus(),
//                 savedOrder.getUser().getId()
//         );
//     }

//     public List<OrderResponse> getAllOrders() {

//         return orderRepository.findAll()
//                 .stream()
//                 .map(order -> new OrderResponse(
//                         order.getId(),
//                         order.getOrderNumber(),
//                         order.getProductName(),
//                         order.getQuantity(),
//                         order.getPrice(),
//                         order.getStatus(),
//                         order.getUser().getId()
//                 ))
//                 .toList();
//     }

//     public OrderResponse getOrderByOrderNumber(String orderNumber) {

//         return orderRepository.findByOrderNumber(orderNumber)
//                 .map(order -> new OrderResponse(
//                         order.getId(),
//                         order.getOrderNumber(),
//                         order.getProductName(),
//                         order.getQuantity(),
//                         order.getPrice(),
//                         order.getStatus(),
//                         order.getUser().getId()
//                 ))
//                 .orElse(null);
//     }
//     public OrderResponse updateOrderStatus(
//         String orderNumber,
//         UpdateOrderStatusRequest request) {

//     Order order = orderRepository.findByOrderNumber(orderNumber)
//             .orElseThrow(() ->
//                     new RuntimeException(
//                             "Order not found: " + orderNumber
//                     )
//             );

//     order.setStatus(request.getStatus());

//     Order updatedOrder = orderRepository.save(order);

//     return new OrderResponse(
//             updatedOrder.getId(),
//             updatedOrder.getOrderNumber(),
//             updatedOrder.getProductName(),
//             updatedOrder.getQuantity(),
//             updatedOrder.getPrice(),
//             updatedOrder.getStatus(),
//             updatedOrder.getUser().getId()
//     );
// }
// public void deleteOrder(Long id) {

//     Order order = orderRepository.findById(id)
//             .orElseThrow(() ->
//                     new OrderNotFoundException(
//                             "Order not found with ID: " + id
//                     )
//             );

//     orderRepository.delete(order);
// }
// }

package order_management_system.service;

import order_management_system.dto.CreateOrderRequest;
import order_management_system.dto.OrderResponse;
import order_management_system.dto.UpdateOrderStatusRequest;
import order_management_system.entity.Order;
import order_management_system.entity.User;
import order_management_system.exception.DuplicateOrderException;
import order_management_system.exception.OrderNotFoundException;
import order_management_system.exception.UserNotFoundException;
import order_management_system.repository.OrderRepository;
import order_management_system.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderService(
            OrderRepository orderRepository,
            UserRepository userRepository) {

        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    public OrderResponse createOrder(CreateOrderRequest request) {

        if (orderRepository.existsByOrderNumber(request.getOrderNumber())) {
            throw new DuplicateOrderException("Order number already exists");
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with ID: " + request.getUserId()
                        )
                );

        Order order = new Order(
                request.getOrderNumber(),
                request.getProductName(),
                request.getQuantity(),
                request.getPrice(),
                request.getStatus(),
                user
        );

        Order savedOrder = orderRepository.save(order);

        return toOrderResponse(savedOrder);
    }

    public List<OrderResponse> getAllOrders() {

        return orderRepository.findAll()
                .stream()
                .map(this::toOrderResponse)
                .toList();
    }

    public OrderResponse getOrderByOrderNumber(String orderNumber) {

        return orderRepository.findByOrderNumber(orderNumber)
                .map(this::toOrderResponse)
                .orElse(null);
    }

    public OrderResponse updateOrderStatus(
            String orderNumber,
            UpdateOrderStatusRequest request) {

        Order order = orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() ->
                        new OrderNotFoundException(
                                "Order not found: " + orderNumber
                        )
                );

        order.setStatus(request.getStatus());

        Order updatedOrder = orderRepository.save(order);

        return toOrderResponse(updatedOrder);
    }

    public void deleteOrder(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new OrderNotFoundException(
                                "Order not found with ID: " + id
                        )
                );

        orderRepository.delete(order);
    }

    private OrderResponse toOrderResponse(Order order) {

        return new OrderResponse(
                order.getId(),
                order.getOrderNumber(),
                order.getProductName(),
                order.getQuantity(),
                order.getPrice(),
                order.getStatus(),
                order.getUser().getId()
        );
    }
}
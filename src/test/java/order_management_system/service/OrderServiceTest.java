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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private OrderService orderService;

    private User user;
    private CreateOrderRequest createOrderRequest;

    @BeforeEach
    void setUp() {

        user = new User(
                "akanksha",
                "akanksha@example.com",
                "password"
        );

        user.setId(1L);

        createOrderRequest = new CreateOrderRequest();

        createOrderRequest.setOrderNumber("ORD-TEST-001");
        createOrderRequest.setProductName("Laptop");
        createOrderRequest.setQuantity(1);
        createOrderRequest.setPrice(new BigDecimal("75000"));
        createOrderRequest.setStatus("PENDING");
        createOrderRequest.setUserId(1L);
    }

    @Test
    void createOrder_shouldCreateOrderSuccessfully() {

        when(orderRepository.existsByOrderNumber("ORD-TEST-001"))
                .thenReturn(false);

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        Order savedOrder = new Order(
                "ORD-TEST-001",
                "Laptop",
                1,
                new BigDecimal("75000"),
                "PENDING",
                user
        );

        savedOrder.setId(10L);

        when(orderRepository.save(any(Order.class)))
                .thenReturn(savedOrder);

        OrderResponse response =
                orderService.createOrder(createOrderRequest);

        assertNotNull(response);
        assertEquals(10L, response.getId());
        assertEquals("ORD-TEST-001", response.getOrderNumber());
        assertEquals("Laptop", response.getProductName());
        assertEquals(1, response.getQuantity());
        assertEquals(
                new BigDecimal("75000"),
                response.getPrice()
        );
        assertEquals("PENDING", response.getStatus());
        assertEquals(1L, response.getUserId());

        verify(orderRepository)
                .existsByOrderNumber("ORD-TEST-001");

        verify(userRepository)
                .findById(1L);

        verify(orderRepository)
                .save(any(Order.class));
    }

    @Test
    void createOrder_shouldThrowExceptionWhenOrderNumberExists() {

        when(orderRepository.existsByOrderNumber("ORD-TEST-001"))
                .thenReturn(true);

        assertThrows(
                DuplicateOrderException.class,
                () -> orderService.createOrder(createOrderRequest)
        );

        verify(orderRepository)
                .existsByOrderNumber("ORD-TEST-001");

        verify(userRepository, never())
                .findById(anyLong());

        verify(orderRepository, never())
                .save(any(Order.class));
    }

    @Test
    void createOrder_shouldThrowExceptionWhenUserNotFound() {

        when(orderRepository.existsByOrderNumber("ORD-TEST-001"))
                .thenReturn(false);

        when(userRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                UserNotFoundException.class,
                () -> orderService.createOrder(createOrderRequest)
        );

        verify(orderRepository)
                .existsByOrderNumber("ORD-TEST-001");

        verify(userRepository)
                .findById(1L);

        verify(orderRepository, never())
                .save(any(Order.class));
    }

    @Test
    void getAllOrders_shouldReturnOrders() {

        Order order1 = new Order(
                "ORD-001",
                "Laptop",
                1,
                new BigDecimal("75000"),
                "PENDING",
                user
        );

        order1.setId(1L);

        Order order2 = new Order(
                "ORD-002",
                "Phone",
                2,
                new BigDecimal("50000"),
                "CONFIRMED",
                user
        );

        order2.setId(2L);

        when(orderRepository.findAll())
                .thenReturn(List.of(order1, order2));

        List<OrderResponse> response =
                orderService.getAllOrders();

        assertNotNull(response);
        assertEquals(2, response.size());

        assertEquals(
                "ORD-001",
                response.get(0).getOrderNumber()
        );

        assertEquals(
                "ORD-002",
                response.get(1).getOrderNumber()
        );

        verify(orderRepository).findAll();
    }

    @Test
    void getOrderByOrderNumber_shouldReturnOrderWhenFound() {

        Order order = new Order(
                "ORD-001",
                "Laptop",
                1,
                new BigDecimal("75000"),
                "PENDING",
                user
        );

        order.setId(1L);

        when(orderRepository.findByOrderNumber("ORD-001"))
                .thenReturn(Optional.of(order));

        OrderResponse response =
                orderService.getOrderByOrderNumber("ORD-001");

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals(
                "ORD-001",
                response.getOrderNumber()
        );

        verify(orderRepository)
                .findByOrderNumber("ORD-001");
    }

    @Test
    void getOrderByOrderNumber_shouldReturnNullWhenNotFound() {

        when(orderRepository.findByOrderNumber("ORD-NOTFOUND"))
                .thenReturn(Optional.empty());

        OrderResponse response =
                orderService.getOrderByOrderNumber("ORD-NOTFOUND");

        assertNull(response);

        verify(orderRepository)
                .findByOrderNumber("ORD-NOTFOUND");
    }

    @Test
    void updateOrderStatus_shouldUpdateSuccessfully() {

        Order order = new Order(
                "ORD-001",
                "Laptop",
                1,
                new BigDecimal("75000"),
                "PENDING",
                user
        );

        order.setId(1L);

        UpdateOrderStatusRequest request =
                new UpdateOrderStatusRequest();

        request.setStatus("CONFIRMED");

        when(orderRepository.findByOrderNumber("ORD-001"))
                .thenReturn(Optional.of(order));

        when(orderRepository.save(any(Order.class)))
                .thenReturn(order);

        OrderResponse response =
                orderService.updateOrderStatus(
                        "ORD-001",
                        request
                );

        assertNotNull(response);
        assertEquals("CONFIRMED", response.getStatus());

        verify(orderRepository)
                .findByOrderNumber("ORD-001");

        verify(orderRepository)
                .save(order);
    }

    @Test
    void deleteOrder_shouldDeleteSuccessfully() {

        Order order = new Order(
                "ORD-001",
                "Laptop",
                1,
                new BigDecimal("75000"),
                "PENDING",
                user
        );

        order.setId(1L);

        when(orderRepository.findById(1L))
                .thenReturn(Optional.of(order));

        orderService.deleteOrder(1L);

        verify(orderRepository)
                .findById(1L);

        verify(orderRepository)
                .delete(order);
    }

    @Test
    void deleteOrder_shouldThrowExceptionWhenOrderNotFound() {

        when(orderRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                OrderNotFoundException.class,
                () -> orderService.deleteOrder(999L)
        );

        verify(orderRepository)
                .findById(999L);

        verify(orderRepository, never())
                .delete(any(Order.class));
    }
}
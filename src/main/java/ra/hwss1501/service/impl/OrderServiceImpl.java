package ra.hwss1501.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.hwss1501.model.dto.request.OrderDTO;
import ra.hwss1501.model.entity.Order;
import ra.hwss1501.model.entity.OrderItem;
import ra.hwss1501.model.entity.Product;
import ra.hwss1501.model.entity.User;
import ra.hwss1501.repository.OrderRepository;
import ra.hwss1501.repository.ProductRepository;
import ra.hwss1501.service.OrderService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Override
    public Order createOrder(OrderDTO orderDTO, User user) {
        Order order = Order.builder()
                .user(user)
                .createdDate(LocalDateTime.now())
                .status("PENDING")
                .totalMoney(BigDecimal.ZERO)
                .build();
        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal totalMoney = BigDecimal.ZERO;
        for (var item : orderDTO.getItems()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            OrderItem orderItem = OrderItem.builder()
                    .quantity(item.getQuantity())
                    .priceBuy(product.getPrice())
                    .order(order)
                    .product(product)
                    .build();
            orderItems.add(orderItem);
            BigDecimal itemPrice = product.getPrice().multiply(new BigDecimal(item.getQuantity()));
            totalMoney = totalMoney.add(itemPrice);
        }
        order.setTotalMoney(totalMoney);
        order.setOrderItems(orderItems);
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getMyOrderHistory(User user) {
        return orderRepository.findByUserOrderByCreatedDateDesc(user);
    }

    @Override
    public List<Order> getAllOrder() {
        return orderRepository.findAll();
    }

    @Override
    public Order updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status.toUpperCase());
        return orderRepository.save(order);
    }
}

package ra.hwss1501.service;

import ra.hwss1501.model.dto.request.OrderDTO;
import ra.hwss1501.model.entity.Order;
import ra.hwss1501.model.entity.User;

import java.util.List;

public interface OrderService {
    Order createOrder(OrderDTO orderDTO, User user);
    List<Order> getMyOrderHistory(User user);
    List<Order> getAllOrder();
    Order updateOrderStatus(Long orderId, String status);
}

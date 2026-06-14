package ra.hwss1501.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ra.hwss1501.model.dto.request.OrderDTO;
import ra.hwss1501.model.dto.response.ApiResponse;
import ra.hwss1501.model.entity.Order;
import ra.hwss1501.security.user_detail.CustomUserDetails;
import ra.hwss1501.service.OrderService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    @PostMapping
    public ResponseEntity<ApiResponse<Order>> createOrder(@Valid @RequestBody OrderDTO orderDTO, @AuthenticationPrincipal CustomUserDetails customUserDetails) {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Thêm đơn hàng thành công",
                orderService.createOrder(orderDTO, customUserDetails.getUser()),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
    @GetMapping("/my")
    public ResponseEntity<ApiResponse<List<Order>>> getMyOrderHistory(@AuthenticationPrincipal CustomUserDetails customUserDetails) {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Lấy thành công lịch sử đơn hàng",
                orderService.getMyOrderHistory(customUserDetails.getUser()),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<Order>>> getAllOrderHistory() {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Lấy toàn bộ đơn hàng thành công",
                orderService.getAllOrder(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
    @PutMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Order>> updateStatus(@Valid @PathVariable Long id, @Valid @RequestBody Map<String, String> statusRequest) {
        String status = statusRequest.get("status");
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Cập nhật trạng thái đơn hàng thành công",
                orderService.updateOrderStatus(id, status),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}

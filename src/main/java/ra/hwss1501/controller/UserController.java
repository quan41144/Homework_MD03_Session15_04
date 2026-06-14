package ra.hwss1501.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ra.hwss1501.model.dto.response.ApiResponse;
import ra.hwss1501.model.dto.response.UserResponseDTO;
import ra.hwss1501.security.user_detail.CustomUserDetails;
import ra.hwss1501.service.UserService;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponseDTO>> getMyProfile(@AuthenticationPrincipal CustomUserDetails customUserDetails) {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Lấy thông tin cá nhân thành công",
                userService.getMyProfile(customUserDetails.getUser()),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
    @PutMapping("/{id}/role")
    public ResponseEntity<ApiResponse<UserResponseDTO>> changeUserRole(@PathVariable Long id, @RequestBody Map<String, String> roleRequest) throws IllegalAccessException {
        String role = roleRequest.get("role");
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Cập nhật vai trò thành công",
                userService.changeUserRole(id, role),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}

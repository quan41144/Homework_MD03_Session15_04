package ra.hwss1501.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.hwss1501.model.dto.request.UserCreateDTO;
import ra.hwss1501.model.dto.request.UserLoginDTO;
import ra.hwss1501.model.dto.request.UserUpdateRoleDTO;
import ra.hwss1501.model.dto.response.ApiResponse;
import ra.hwss1501.model.dto.response.AuthResponse;
import ra.hwss1501.service.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody UserCreateDTO userCreateDTO) {
        return new ResponseEntity<>(authService.register(userCreateDTO), HttpStatus.CREATED);
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody UserLoginDTO userLoginDTO) {
        return new ResponseEntity<>(new AuthResponse(
                authService.login(userLoginDTO).getAccessToken(),
                authService.login(userLoginDTO).getRefreshToken()
        ), HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> updateRole(@Valid @PathVariable Long id, @Valid @RequestBody UserUpdateRoleDTO userUpdateRoleDTO) {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Cập nhật thành công",
                authService.updateRole(id, userUpdateRoleDTO),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}

package ra.hwss1501.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ra.hwss1501.exception.ResourceNotFoundException;
import ra.hwss1501.model.dto.request.UserCreateDTO;
import ra.hwss1501.model.dto.request.UserLoginDTO;
import ra.hwss1501.model.dto.request.UserUpdateRoleDTO;
import ra.hwss1501.model.dto.response.AuthResponse;
import ra.hwss1501.model.entity.User;
import ra.hwss1501.repository.UserRepository;
import ra.hwss1501.security.jwt.JwtProvider;
import ra.hwss1501.service.AuthService;
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtProvider jwtProvider;

    @Override
    public String register(UserCreateDTO userCreateDTO) {
        if (userRepository.existsByEmail(userCreateDTO.getEmail())) {
            throw new RuntimeException("Email đã tồn tại!");
        }
        User user = User.builder()
                .phone(userCreateDTO.getPhone())
                .password(passwordEncoder.encode(userCreateDTO.getPassword()))
                .email(userCreateDTO.getEmail())
                .role("USER")
                .build();
        userRepository.save(user);
        return "Đăng ký thành công!";
    }

    @Override
    public String updateRole(Long id, UserUpdateRoleDTO userUpdateRoleDTO) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tài khoản"));
        if (userUpdateRoleDTO.getEmail().equals(user.getEmail())) {
            user.setRole(userUpdateRoleDTO.getRole());
            userRepository.save(user);
            return "Cập nhật tài khoản thành công!";
        }
        throw new RuntimeException("Cập nhật tài khoản không thành công!");
    }

    @Override
    public AuthResponse login(UserLoginDTO userLoginDTO) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(userLoginDTO.getEmail(), userLoginDTO.getPassword())
        );
        String accessToken = jwtProvider.generateAccessToken(userLoginDTO.getEmail());
        String refreshToken = jwtProvider.generateRefreshToken(userLoginDTO.getEmail());
        return new AuthResponse(accessToken, refreshToken);
    }
}

package ra.hwss1501.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.hwss1501.exception.ResourceNotFoundException;
import ra.hwss1501.model.dto.response.UserResponseDTO;
import ra.hwss1501.model.entity.User;
import ra.hwss1501.repository.UserRepository;
import ra.hwss1501.service.UserService;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    @Transactional
    public UserResponseDTO changeUserRole(Long userId, String role) throws IllegalAccessException {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tài khoản có ID " + userId));
        String formatedRole = role.toUpperCase().trim();
        if (!formatedRole.equals("ADMIN") && !formatedRole.equals("STAFF") && !formatedRole.equals("USER") && !formatedRole.equals("CUSTOMER")) {
            throw new IllegalAccessException("Role không hợp lệ");
        }
        user.setRole(formatedRole);
        userRepository.save(user);
        return UserResponseDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
    }

    @Override
    public UserResponseDTO getMyProfile(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
    }
}

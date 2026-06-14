package ra.hwss1501.service;

import ra.hwss1501.model.dto.response.UserResponseDTO;
import ra.hwss1501.model.entity.User;

public interface UserService {
    UserResponseDTO changeUserRole(Long userId, String role) throws IllegalAccessException;
    UserResponseDTO getMyProfile(User user);
}

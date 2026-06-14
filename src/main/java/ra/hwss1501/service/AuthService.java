package ra.hwss1501.service;

import ra.hwss1501.model.dto.request.UserCreateDTO;
import ra.hwss1501.model.dto.request.UserLoginDTO;
import ra.hwss1501.model.dto.request.UserUpdateRoleDTO;
import ra.hwss1501.model.dto.response.AuthResponse;

public interface AuthService {
    String register(UserCreateDTO userCreateDTO);
    String updateRole(Long id, UserUpdateRoleDTO userUpdateRoleDTO);
    AuthResponse login(UserLoginDTO userLoginDTO);
}

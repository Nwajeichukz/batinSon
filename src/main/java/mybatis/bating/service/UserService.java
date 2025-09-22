package mybatis.bating.service;

import mybatis.bating.dto.UserDto;
import mybatis.bating.mapper.UserMapper;
import mybatis.bating.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public void saveUser(UserDto dto) {
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setName(dto.getName());
        userMapper.save(user);
    }
}

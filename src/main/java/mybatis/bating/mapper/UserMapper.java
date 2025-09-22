package mybatis.bating.mapper;

import mybatis.bating.dto.UserDto;
import mybatis.bating.model.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
//    User findAll();

    void save(User user);
}

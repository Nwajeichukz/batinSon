package mybatis.bating.controller;

import mybatis.bating.dto.UserDto;
import mybatis.bating.model.User;
import mybatis.bating.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public void save(@RequestBody UserDto user) {
        userService.saveUser(user);
    }

//    @GetMapping("/{id}")
//    public User findById(@PathVariable String id) {
//        return userService.getUser(id);
//    }
//
//    @GetMapping
//    public List<User> findAll() {
//        return userService.getAllUsers();
//    }


//    @PutMapping("/{id}")
//    public void update(@PathVariable String id, @RequestBody User user) {
//        user.setId(id);
//        userService.updateUser(user);
//    }

}

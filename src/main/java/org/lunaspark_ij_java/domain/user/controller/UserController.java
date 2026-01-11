package org.lunaspark_ij_java.domain.user.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.lunaspark_ij_java.domain.user.dto.CreateUserDTO;
import org.lunaspark_ij_java.domain.user.dto.UserDTO;
import org.lunaspark_ij_java.domain.user.service.UserService;
import org.lunaspark_ij_java.domain.user.entity.User;

import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.logging.Logger;

@RestController
@Tag(name = "User Management", description = "Operations related to user management")
@RequestMapping("/users")
public class UserController {
    Logger logger = Logger.getLogger("org.lunaspark_ij_java.users.app.controller.UserController");

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /** 查詢全部使用者 */
    @GetMapping
    // @PreAuthorize("permitAll()")
    @PreAuthorize("isAuthenticated()")
    public List<UserDTO> getAllUsers() {
        return userService.findAll();
        // return userService.findAll()
        // .stream()
        // .filter(user -> !user.isDeleted()) // 過濾已刪除的使用者
        // .toList();
    }

    /** 查詢單一使用者 */
    @GetMapping("/{id}")
    public UserDTO getUserById(@PathVariable String id,
                               @RequestHeader(value = "Authorization") String authorizationHeader) {
        // 使用 SupabaseAuthService 驗證 JWT
        String jwtToken = authorizationHeader.substring(7);
        // logger.info("JWT Token: " + jwtToken);
        if (jwtToken.isEmpty()) {
            throw new RuntimeException("JWT token is missing");
        }
        // supabaseAuthService.validateToken(jwtToken);

        return userService.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    /** 新增使用者 */
    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody CreateUserDTO dto) {
        User created = userService.create(dto); // ② 將 DTO 交給 Service
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /** 更新使用者 */
    @PutMapping("/{id}")
    public User updateUser(@PathVariable String id, @RequestBody User user) {
        return userService.update(id, user)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    /** 軟刪除使用者 */
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable String id) {
        userService.delete(id, true);
    }
}

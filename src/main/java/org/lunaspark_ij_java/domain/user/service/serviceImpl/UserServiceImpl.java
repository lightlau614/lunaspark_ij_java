package org.lunaspark_ij_java.domain.user.service.serviceImpl;

import org.lunaspark_ij_java.domain.user.dto.CreateUserDTO;
import org.lunaspark_ij_java.domain.user.dto.UserDTO;
import org.lunaspark_ij_java.domain.user.entity.User;
import org.lunaspark_ij_java.domain.user.repository.UserRepository;
import org.lunaspark_ij_java.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository userRepository;

    @Override
    public List<UserDTO> findAll() {
        List<User> users = userRepository.find(new Query());
        return users.stream()
                .map(this::mapToUserDTO)
                .toList();
    }

    @Override
    public Optional<UserDTO> findById(String id) {
        Query query = new Query(Criteria.where("id").is(id));
        return userRepository.findOne(query)
                .map(this::mapToUserDTO); // ✅ Now works
    }

    @Override
    public User create(CreateUserDTO userDto) {
        List<String> type = Optional.ofNullable(userDto.getType())
                .filter(t -> !t.isEmpty())
                .orElse(List.of("Normal"));

        String timezone = Optional.ofNullable(userDto.getTimezone())
                .orElse("Asia/Taipei");

        List<String> language = Optional.ofNullable(userDto.getLanguage())
                .orElse(List.of());

        User newUser = User.builder()
                .username(userDto.getUsername())
                .password(userDto.getPassword())
                .email(userDto.getEmail())
                .birthday(userDto.getBirthday())
                .type(type)
                .avatar(userDto.getAvatar())
                .country(userDto.getCountry())
                .primary(userDto.getPrimary())
                .timezone(timezone)
                .language(language)
                .character(null)
                .credits(0)
                .build();

        return userRepository.create(newUser);
    }

    @Override
    public Optional<User> update(String id, User user) {
        Query query = new Query(Criteria.where("id").is(id));
        Update update = new Update()
                .set("username", user.getUsername())
                .set("email", user.getEmail())
                .set("birthday", user.getBirthday())
                .set("type", user.getType())
                .set("avatar", user.getAvatar())
                .set("country", user.getCountry())
                .set("primary", user.getPrimary())
                .set("timezone", user.getTimezone())
                .set("language", user.getLanguage());

        return userRepository.update(query, update);
    }

    @Override
    public void delete(String id, boolean soft) {
        Query query = new Query(Criteria.where("id").is(id));
        userRepository.delete(query, soft);
    }

    @Override
    public Optional<User> findByEmailPassword(String email, String password) {
        Query query = new Query(Criteria.where("email").is(email)
                .and("password").is(password));
        return userRepository.findOne(query);
    }

    /**
     * Helper method to map User entity to UserDTO.
     * Note: This simplified version doesn't fetch purchases/bookings.
     * Add PurchasesRepository and BookingsRepository for full mapping.
     */
    private UserDTO mapToUserDTO(User user) {
        return new UserDTO(user);
    }
}

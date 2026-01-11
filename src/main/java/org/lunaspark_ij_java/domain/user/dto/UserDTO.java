package org.lunaspark_ij_java.domain.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.lunaspark_ij_java.domain.user.entity.User;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;

@Data
@Schema(name = "UserDataObject", description = "User data object for API responses")
public class UserDTO {
    private String id;
    private String username;
    private String email;
    private String avatar;
    private String country;
    private String primary;
    private String timezone;
    private String character;
    private String token;
    private List<String> type;
    private String birthday;
    private LocalDateTime createdOn;
    private LocalDateTime lastUpdatedOn;
    private LocalDateTime deletedOn;
    private Integer credits;
    private List<String> language;
    private List<String> purchases;  // Changed to List<String> IDs
    private List<String> bookings;   // Changed to List<String> IDs

    // Constructor for basic User mapping (used in service)
    public UserDTO(User user) {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        this.id = user.getId();
        this.username = user.getUsername();
        this.email = user.getEmail();
        this.avatar = user.getAvatar();
        this.country = user.getCountry();
        this.primary = user.getPrimary();
        this.timezone = user.getTimezone();
        this.character = user.getCharacter();
        this.token = user.getToken();

        this.type = user.getType() != null ? user.getType() : Collections.emptyList();
        this.language = user.getLanguage() != null ? user.getLanguage() : Collections.emptyList();

        this.birthday = user.getBirthday() != null ? user.getBirthday().format(dateFormatter) : null;
        this.createdOn = user.getCreatedOn();
        this.lastUpdatedOn = user.getLastUpdatedOn();
        this.deletedOn = user.getDeletedOn();
        this.credits = user.getCredits();
    }

    public boolean isDeleted() {
        return deletedOn != null;
    }
}

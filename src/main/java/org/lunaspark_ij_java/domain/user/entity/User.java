package org.lunaspark_ij_java.domain.user.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.PersistenceConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@Document(collection = "users")
public class User {

    @Id
    private String id = UUID.randomUUID().toString();

    private String username;
    private String password;
    private String email;
    private LocalDate birthday;
    private LocalDateTime createdOn = LocalDateTime.now();
    private LocalDateTime lastUpdatedOn;
    private LocalDateTime deletedOn;

    private List<String> type;

    private String avatar;
    private String country;
    private String primary;
    private String timezone;
    private List<String> language;

    private String character;
    private Integer credits;
    private String token;

    public boolean isDeleted() {
        return deletedOn != null;
    }

    @PersistenceConstructor
    public User(String id,
                String username,
                String password,
                String email,
                LocalDate birthday,
                LocalDateTime createdOn,
                LocalDateTime lastUpdatedOn,
                LocalDateTime deletedOn,
                List<String> type,
                String avatar,
                String country,
                String primary,
                String timezone,
                List<String> language,
                String character,
                Integer credits,
                String token) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
        this.birthday = birthday;
        this.createdOn = createdOn;
        this.lastUpdatedOn = lastUpdatedOn;
        this.deletedOn = deletedOn;
        this.type = type != null ? type : List.of("Normal");
        this.avatar = avatar;
        this.country = country;
        this.primary = primary;
        this.timezone = timezone != null ? timezone : "Asia/Taipei";
        this.language = language != null ? language : List.of();
        this.character = character;
        this.credits = credits != null ? credits : 0;
        this.token = token;
    }

}
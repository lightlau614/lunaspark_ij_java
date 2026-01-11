package org.lunaspark_ij_java.domain.user.dto;

import graphql.annotations.GraphQLName;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

/**
 * DTO for creating new users via API requests.
 * Contains validation constraints and OpenAPI documentation.
 */
@Data
@GraphQLName("UserCreateDataObject")
@Schema(name = "UserCreateDataObject", description = "User creation input data")
public class CreateUserDTO {

    @Schema(description = "User account name", example = "test", required = true)
    @NotBlank(message = "Username is required")
    private String username;

    @Schema(description = "User password", example = "abc123", required = true)
    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 20, message = "Password must be between 6 and 20 characters")
    private String password;

    @Schema(description = "User email", example = "test@test.com", required = true)
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @Schema(description = "User type", example = "[\"Normal\"]", required = false)
    private List<String> type;

    @Schema(description = "User birthday", example = "2000-01-01", required = false)
    @Past(message = "Birthday must be in the past")
    private LocalDate birthday;

    @Schema(description = "User avatar URL", example = "https://example.com/avatar.png", required = false)
    private String avatar;

    @Schema(description = "User country", example = "Taiwan", required = false)
    private String country;

    @Schema(description = "User primary language", example = "zh-TW", required = false)
    private String primary;

    @Schema(description = "User timezone", example = "Asia/Taipei", required = false)
    private String timezone;

    @Schema(description = "User preferred languages", example = "[\"zh-TW\", \"en-US\"]", required = false)
    private List<String> language;
}

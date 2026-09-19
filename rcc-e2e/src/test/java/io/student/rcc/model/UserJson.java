package io.student.rcc.model;

import io.qameta.allure.internal.shadowed.jackson.annotation.JsonInclude;
import io.qameta.allure.internal.shadowed.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.UUID;


@JsonInclude(JsonInclude.Include.NON_NULL)
public record UserJson(
        @JsonProperty("id")
        UUID id,
        @JsonProperty("username")
        String username,
        @JsonProperty("password")
        String password,
        @JsonProperty("enabled")
        int enabled,
        @JsonProperty("account_non_expired")
        int account_non_expired,
        @JsonProperty("account_non_locked")
        int account_non_locked,
        @JsonProperty("credentials_non_expired")
        int credentials_non_expired) {
}

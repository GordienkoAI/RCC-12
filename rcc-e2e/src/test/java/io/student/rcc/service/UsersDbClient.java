package io.student.rcc.service;

import io.qameta.allure.internal.shadowed.jackson.annotation.JsonProperty;
import io.student.rcc.config.Config;
import io.student.rcc.model.UserJson;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.UUID;

public class UsersDbClient implements UsersClient{

    private static final Config CFG = Config.getInstance();

    final String userId = UUID.randomUUID().toString();
    private final PasswordEncoder passwordEncoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();

    @Override
    public UserJson createUser(UserJson user) {
            final JdbcTemplate jdbcTemplate = new JdbcTemplate(
                    new SingleConnectionDataSource(
                            CFG.spendJdbcUrl(),
                            CFG.dbUserName(),
                            CFG.dbPassword(),
                            false
                    )
            );

            KeyHolder keyHolder = new GeneratedKeyHolder();

            jdbcTemplate.update(
                    con -> {
                        PreparedStatement ps = con.prepareStatement(
                            """
                            INSERT INTO `rococo-auth`.`user` (id, username, password, enabled, account_non_expired, account_non_locked, credentials_non_expired)
                            VALUES (uuid_to_bin(?,true),?,?,?,?,?,?);
                            """,
                            Statement.RETURN_GENERATED_KEYS
                        );
                        ps.setString(1, UUID.randomUUID().toString());
                        ps.setString(2, user.username());
                        ps.setString( 3, user.password());
                        ps.setInt(4, user.enabled());
                        ps.setInt(5, user.account_non_expired());
                        ps.setInt(6, user.account_non_locked());
                        ps.setInt(7, user.credentials_non_expired());
                        return ps;
            }
            );

            return new UserJson(
                    (UUID) user.id(),
                    user.username(),
                    user.password(),
                    user.enabled(),
                    user.account_non_expired(),
                    user.account_non_locked(),
                    user.credentials_non_expired());
    }
}

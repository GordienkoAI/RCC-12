package io.student.rcc.config;

public interface Config {

    static Config getInstance(){
        return LegalConfig.INSTANCE;
    }

    String frontUrl();

    String spendJdbcUrl();

    String dbUserName();

    String dbPassword();
}

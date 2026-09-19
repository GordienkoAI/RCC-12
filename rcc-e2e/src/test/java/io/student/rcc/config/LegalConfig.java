package io.student.rcc.config;

public enum LegalConfig implements Config{
    INSTANCE;

    @Override
    public String frontUrl() {
        return "http://localhost:3000/";
    }

    @Override
    public String spendJdbcUrl() {
        return "jdbc:mysql://localhost:3306/mysql";
    }

    @Override
    public String dbUserName() {

        return "root";
    }

    @Override
    public String dbPassword() {

        return "secret";
    }
}

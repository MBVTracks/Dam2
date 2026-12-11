package com.example.hospitalcrud.dao.utilities;

import com.example.hospitalcrud.config.Configuration;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.stereotype.Component;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@Component
public class DBConnectionPool {
    private final Configuration configuration;
    private final DataSource dataSource;

    public DBConnectionPool() {
        this.configuration = Configuration.getInstance();
        this.dataSource = getHikariPool();
    }

    private DataSource getHikariPool(){
        HikariConfig hikariConfig = new HikariConfig();

        hikariConfig.setJdbcUrl(configuration.getURL());
        hikariConfig.setDriverClassName(configuration.getDriver());
        hikariConfig.setUsername(configuration.getUsername());
        hikariConfig.setPassword(configuration.getPassword());
        hikariConfig.setMaximumPoolSize(4);

        hikariConfig.addDataSourceProperty("cachePrepStmts", true);
        hikariConfig.addDataSourceProperty("prepStmtCacheSize", 250);
        hikariConfig.addDataSourceProperty("prepStmtCacheSqlLimit", 2048);

        return new HikariDataSource(hikariConfig);
    }

    public Connection getConnection(){
        Connection connection;

        try {
            connection = dataSource.getConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return connection;
    }

//    public void closeConnection(Connection connection){
//        try {
//            connection.close();
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public void closePool(){
//        ((HikariDataSource) dataSource).close();
//    }
}
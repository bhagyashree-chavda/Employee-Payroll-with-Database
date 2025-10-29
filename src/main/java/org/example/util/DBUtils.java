package org.example.util;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class DBUtils {

    private static BasicDataSource dataSource;

    static {
        dataSource = new BasicDataSource();
        dataSource.setUrl(ConfigReader.getProperty("db.url"));
        dataSource.setUsername(ConfigReader.getProperty("db.username"));
        dataSource.setPassword(ConfigReader.getProperty("db.password"));

        dataSource.setMinIdle(5);
        dataSource.setMaxIdle(10);
        dataSource.setMaxOpenPreparedStatements(100);
    }

        public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();


    }
}

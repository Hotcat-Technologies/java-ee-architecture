package lk.acpt.demoee.db;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DBConnection {

    private static DBConnection dbConnection;
    private HikariDataSource dataSource; // this is the Connection Pool object

    private DBConnection() {
        // 1. Creat Configuration
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/afsd_11");
        config.setUsername("root");
        config.setPassword("afsd");
        config.setDriverClassName("com.mysql.cj.jdbc.Driver");

        // 2. Pool Settings
        config.setMaximumPoolSize(10); // maximum Connections in the Pool
        config.setMinimumIdle(5);      // minimum idle connections in the Pool
        config.setIdleTimeout(30000);  // 30 seconds

        // 3. DataSource Object
        dataSource = new HikariDataSource(config);
    }

    public static DBConnection getDbConnection() {
        if (dbConnection == null) {
            dbConnection = new DBConnection();
        }
        return dbConnection;
    }

    // Get Connection from the Pool
    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}


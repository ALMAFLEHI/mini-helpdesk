package com.mohammed.helpdesk.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    // ✅ MySQL JDBC URL (fixed for "Public Key Retrieval is not allowed")
    private static final String URL =
            "jdbc:mysql://localhost:3306/helpdesk_db"
            + "?useSSL=false"
            + "&serverTimezone=UTC"
            + "&allowPublicKeyRetrieval=true";

    // ✅ MySQL user created for the app
    private static final String USER = "CHANGE_ME";

    // ✅ Password for the MySQL user
    private static final String PASS = "CHANGE_ME";

    // ✅ Force-load MySQL driver (helps avoid classloading issues in Tomcat/Eclipse)
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(
                "MySQL JDBC Driver not found. Put mysql-connector-j-*.jar in WEB-INF/lib and restart Tomcat.",
                e
            );
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

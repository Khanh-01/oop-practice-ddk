package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyJDBC {

  private static final String URL = "jdbc:mysql://localhost:3306/vehicle_management";
  private static final String USER = "root";
  private static final String PASS = "123456";

  static {

    try {
      Class.forName("com.mysql.cj.jdbc.Driver");
      System.out.println("Driver load thành công");

    } catch (ClassNotFoundException e) {
      System.err.println("Không thấy Driver MySQL");
      e.printStackTrace();
    }
  }

  public static Connection getConnection() throws SQLException {
    return DriverManager.getConnection(URL, USER, PASS);
  }
}
package com.tcs.edureka;
import java.sql.*;

/**
 * Hello world!
 */


public class App {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        System.out.println("Hello FALGUNIII!");

        Class.forName("com.mysql.cj.jdbc,Driver");
        String url ="jdbc:mysql://localhost:3306/test";
        String userName ="";
        String password ="";


        Connection con = DriverManager.getConnection("");
    }
}

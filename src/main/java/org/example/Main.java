package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class Main {
    public static void main(String[] args) throws SQLException {

        String url = "jdbc:postgresql://localhost:5432/SMS";
        String userName = "postgres";
        String password = "123";

        Connection connection = DriverManager.getConnection(url , userName , password);

        String sql = """
                
             create table students(
                ID int primary key,
                Full_Name varchar(50),
                Email_address varchar(50) unique ,
                Age int check(Age >= 20)
                )
                """;
        Statement statement = connection.createStatement();
        statement.execute(sql);
    }
}
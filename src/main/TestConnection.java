package main;

import db.DBConnection;
import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {
        Connection con = DBConnection.getConnection();

        if (con != null) {
            System.out.println("Connected successfully to MySQL!");
        } else {
            System.out.println("Connection failed!");
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class ConexaoDB {

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/Projeto_Sekiro";
        String user = "root";
        String password = "root";

        return DriverManager.getConnection(url, user, password);
    }
}

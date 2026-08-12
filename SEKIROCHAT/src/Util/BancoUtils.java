/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

import Model.ConexaoDB;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class BancoUtils {

    public static void TabelaJogadores() throws SQLException {
        Connection conexao = ConexaoDB.getConnection();
        if (conexao != null) {
            String sql = "create table if not exists Jogadores ("
                    + "id int auto_increment not null primary key,"
                    + "nome varchar(50) not null,"
                    + "vida int not null"
                    + ");";

            try (Statement st = conexao.createStatement()) {
                st.execute(sql);
                System.out.println("Tabela 'Jogadores' criada com sucesso!");
            } catch (SQLException e) {
                System.out.println("Erro ao criar tabela 'Jogadores': " + e.getMessage());
            } finally {
                try {
                    conexao.close();
                } catch (SQLException e) {
                    System.out.println("Erro ao fechar conexão: " + e.getMessage());
                }
            }
        }
    }

}

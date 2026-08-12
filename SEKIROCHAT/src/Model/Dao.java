/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class Dao {

    private final Connection con;

    public Dao() throws SQLException {
        con = ConexaoDB.getConnection();
    }

    // ---------- CREATE ----------
    public int inserirJogador(jogador jogador) throws SQLException {
        String sql = "insert into Jogadores (nome, vida) values (?, ?);";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, jogador.getNome());
            pst.setInt(2, jogador.getVida());
            return pst.executeUpdate();
        }
    }
}

//    // ---------- READ (todos) ----------
//    public List<jogador> listarJogadores() throws SQLException {
//        List<jogador> lista = new ArrayList<>();
//        String sql = "select id, nome, vida from Jogadores;";
//        try (PreparedStatement pst = con.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {
//            while (rs.next()) {
//                lista.add(new jogador(rs.getInt("id"), rs.getInt("vida"), rs.getString("nome")));
//            }
//        }
//        return lista;
//    }
//
//    // ---------- READ (por id) ----------
//    public jogador buscarPorId(int id) throws SQLException {
//        String sql = "select id, nome, vida from Jogadores where id = ?;";
//        try (PreparedStatement pst = con.prepareStatement(sql)) {
//            pst.setInt(1, id);
//            try (ResultSet rs = pst.executeQuery()) {
//                if (rs.next()) {
//                    return new jogador(rs.getInt("id"), rs.getInt("vida"), rs.getString("nome"));
//                }
//            }
//        }
//        return null;
//    }
//
//    // ---------- UPDATE ----------
//    public int atualizarJogador(jogador jogador) throws SQLException {
//        String sql = "update Jogadores set nome = ?, vida = ? where id = ?;";
//        try (PreparedStatement pst = con.prepareStatement(sql)) {
//            pst.setString(1, jogador.getNome());
//            pst.setInt(2, jogador.getVida());
//            pst.setInt(3, jogador.getId());
//            return pst.executeUpdate();
//        }
//    }
//
//    // ---------- DELETE ----------
//    public int deletarJogador(int id) throws SQLException {
//        String sql = "delete from Jogadores where id = ?;";
//        try (PreparedStatement pst = con.prepareStatement(sql)) {
//            pst.setInt(1, id);
//            return pst.executeUpdate();
//        }
//    }
//
//    public void fecharConexao() throws SQLException {
//        if (con != null && !con.isClosed()) {
//            con.close();
//        }
//    }
//}

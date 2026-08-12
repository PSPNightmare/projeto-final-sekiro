/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Dao;
import Model.jogador;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author BERNARDOMACHADODEBOR
 */
public class JogadorCONTROLLER {

    private Dao dao;

    public JogadorCONTROLLER() {
        try {
            dao = new Dao();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco: " + e.getMessage());
        }
    }

    // ---------- CREATE ----------
    public boolean inserirJogador(String nome, int vida) {
        try {
            jogador j = new jogador(0, vida, nome);
            dao.inserirJogador(j);
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir jogador: " + e.getMessage());
            return false;
        }
    }
}
//    // ---------- READ (todos) ----------
//    public List<jogador> listarJogadores() {
//        try {
//            return dao.listarJogadores();
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(null, "Erro ao listar jogadores: " + e.getMessage());
//            return null;
//        }
//    }
//
//    // ---------- READ (por id) ----------
//    public jogador buscarJogador(int id) {
//        try {
//            return dao.buscarPorId(id);
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(null, "Erro ao buscar jogador: " + e.getMessage());
//            return null;
//        }
//    }
//
//
//    // ---------- DELETE ----------
//    public boolean deletarJogador(int id) {
//        try {
//            dao.deletarJogador(id);
//            return true;
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(null, "Erro ao deletar jogador: " + e.getMessage());
//            return false;
//        }
//    }
//}

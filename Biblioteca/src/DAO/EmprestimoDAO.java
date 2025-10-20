
package DAO;

import DTO.EmprestimoDTO;
import VIEW.TelaEmprestimo;
import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class EmprestimoDAO {
    
    Connection conexao = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    
    public EmprestimoDAO() {
        try {
            conexao = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bibliotecaProjeto", "root", "gaby2008");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
   public void registrarEmprestimo(EmprestimoDTO emprestimo) {
    String sql = "INSERT INTO emprestimos (id_usuario, id_livro, data_emprestimo, data_devolucao, status) "
               + "VALUES (?, ?, ?, ?, ?)";

    try (Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/bibliotecaProjeto", "root", "gaby2008");
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, emprestimo.getId_usuario());
        pst.setInt(2, emprestimo.getId_livro());
        pst.setDate(3, emprestimo.getData_emprestimo());
        pst.setDate(4, emprestimo.getData_devolucao());
        pst.setString(5, emprestimo.getStatus());

        pst.executeUpdate();

        JOptionPane.showMessageDialog(null, "Empréstimo registrado com sucesso!");

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erro ao registrar empréstimo: " + e.getMessage());
    }
}
   
      
     
    
    public List<EmprestimoDTO> buscarEmprestimosPorLivro(int idLivro) {
        List<EmprestimoDTO> lista = new ArrayList<>();

        String sql = "SELECT e.id_emprestimo, e.id_usuario, e.id_livro, "
                   + "c.nome AS nome_cliente, l.titulo AS nome_livro, "
                   + "e.data_emprestimo, e.data_devolucao, e.status "
                   + "FROM emprestimos e "
                   + "INNER JOIN livros l ON e.id_livro = l.id_livro "
                   + "INNER JOIN clientes c ON e.id_usuario = c.id_cliente "
                   + "WHERE e.id_livro = ?";

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bibliotecaProjeto", "root", "gaby2008");
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, idLivro);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                EmprestimoDTO emp = new EmprestimoDTO();
                emp.setId_emprestimo(rs.getInt("id_emprestimo"));
                emp.setId_usuario(rs.getInt("id_usuario"));
                emp.setId_livro(rs.getInt("id_livro"));
                emp.setData_emprestimo(rs.getDate("data_emprestimo"));
                emp.setData_devolucao(rs.getDate("data_devolucao"));
                emp.setStatus(rs.getString("status"));
                emp.setNome_cliente(rs.getString("nome_cliente"));
                emp.setNome_livro(rs.getString("nome_livro"));

                lista.add(emp);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar empréstimos por livro: " + e.getMessage());
        }

        return lista;
    }
      
      public List<EmprestimoDTO> listarTodosEmprestimos() {
        List<EmprestimoDTO> lista = new ArrayList<>();

        String sql = "SELECT e.id_emprestimo, e.id_usuario, e.id_livro, "
                   + "c.nome AS nome_cliente, l.titulo AS nome_livro, "
                   + "e.data_emprestimo, e.data_devolucao, e.status "
                   + "FROM emprestimos e "
                   + "INNER JOIN livros l ON e.id_livro = l.id_livro "
                   + "INNER JOIN clientes c ON e.id_usuario = c.id_cliente "
                   + "ORDER BY e.id_emprestimo DESC";

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bibliotecaProjeto", "root", "gaby2008");
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                EmprestimoDTO emp = new EmprestimoDTO();

                emp.setId_emprestimo(rs.getInt("id_emprestimo")); 
                emp.setId_usuario(rs.getInt("id_usuario"));       
                emp.setId_livro(rs.getInt("id_livro"));           
                emp.setNome_cliente(rs.getString("nome_cliente")); 
                emp.setNome_livro(rs.getString("nome_livro"));     
                emp.setData_emprestimo(rs.getDate("data_emprestimo"));
                emp.setData_devolucao(rs.getDate("data_devolucao"));
                emp.setStatus(rs.getString("status"));

                lista.add(emp);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar empréstimos: " + e.getMessage());
        }

        return lista;
    }
      
   
}

 






   
package DAO;

import DTO.LivroDTO;
import VIEW.TelaEmprestimo;
import VIEW.TelaLivro;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class LivroDAO {

    Connection conexao = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    // 🔹 INSERIR LIVRO
    public void inserirLivro(LivroDTO objLivroDTO) {
        String sql = "INSERT INTO livros (titulo, autor, ano_publicacao, genero, quantidade) VALUES (?, ?, ?, ?, ?)";
        conexao = ConexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, objLivroDTO.getTitulo());
            pst.setString(2, objLivroDTO.getAutor());
            pst.setInt(3, objLivroDTO.getAno_publicacao());
            pst.setString(4, objLivroDTO.getGenero());
            pst.setInt(5, objLivroDTO.getQuantidade());

            int add = pst.executeUpdate();
            if (add > 0) {
                JOptionPane.showMessageDialog(null, "Livro cadastrado com sucesso!");
                limparCampos();
            }

            pst.close();
            conexao.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro no método inserirLivro: " + e.getMessage());
        }
    }

    // 🔹 PESQUISAR LIVRO POR ID
    public void pesquisar(LivroDTO objLivroDTO) {
        String sql = "SELECT * FROM livros WHERE id_livro = ?";
        conexao = ConexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, objLivroDTO.getId_livro());
            rs = pst.executeQuery();

            if (rs.next()) {
                TelaLivro.txtIDlivro.setText(String.valueOf(rs.getInt("id_livro")));
                TelaLivro.txtTitulo.setText(rs.getString("titulo"));
                TelaLivro.txtAutor.setText(rs.getString("autor"));
                TelaLivro.txtAno.setText(String.valueOf(rs.getInt("ano_publicacao")));
                TelaLivro.txtGenero.setText(rs.getString("genero"));
                TelaLivro.txtQuantidade.setText(String.valueOf(rs.getInt("quantidade")));
            } else {
                JOptionPane.showMessageDialog(null, "Livro não encontrado!");
                limparCampos();
            }

            rs.close();
            pst.close();
            conexao.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro no método pesquisar: " + e.getMessage());
        }
    }

    // 🔹 LISTAR EMPRÉSTIMOS POR LIVRO
    public void listarEmprestimosPorLivro(LivroDTO objLivroDTO, JTable tabela) {
        String sql = "SELECT e.id_emprestimo, c.nome AS nome_cliente, "
                + "e.data_emprestimo, e.data_devolucao, e.status "
                + "FROM emprestimos e "
                + "JOIN clientes c ON e.id_cliente = c.id_cliente "
                + "WHERE e.id_livro = ?";

        conexao = ConexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, objLivroDTO.getId_livro());
            rs = pst.executeQuery();

            DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
            modelo.setRowCount(0);

            boolean encontrou = false;
            while (rs.next()) {
                encontrou = true;
                modelo.addRow(new Object[]{
                    rs.getInt("id_emprestimo"),
                    rs.getString("nome_cliente"),
                    rs.getDate("data_emprestimo"),
                    rs.getDate("data_devolucao"),
                    rs.getString("status")
                });
            }

            if (!encontrou) {
                JOptionPane.showMessageDialog(null, "Nenhum empréstimo encontrado para este livro!");
            }

            rs.close();
            pst.close();
            conexao.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar empréstimos: " + e.getMessage());
        }
    }

    // 🔹 EDITAR LIVRO
    public void editar(LivroDTO objLivroDTO) {
        String sql = "UPDATE livros SET titulo = ?, autor = ?, ano_publicacao = ?, genero = ?, quantidade = ? WHERE id_livro = ?";
        conexao = ConexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, objLivroDTO.getTitulo());
            pst.setString(2, objLivroDTO.getAutor());
            pst.setInt(3, objLivroDTO.getAno_publicacao());
            pst.setString(4, objLivroDTO.getGenero());
            pst.setInt(5, objLivroDTO.getQuantidade());
            pst.setInt(6, objLivroDTO.getId_livro());

            int add = pst.executeUpdate();
            if (add > 0) {
                JOptionPane.showMessageDialog(null, "Livro atualizado com sucesso!");
                limparCampos();
            }

            pst.close();
            conexao.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro no método editar: " + e.getMessage());
        }
    }

    // 🔹 LIMPAR CAMPOS
    public void limparCampos() {
        TelaLivro.txtIDlivro.setText(null);
        TelaLivro.txtTitulo.setText(null);
        TelaLivro.txtAutor.setText(null);
        TelaLivro.txtAno.setText(null);
        TelaLivro.txtGenero.setText(null);
        TelaLivro.txtQuantidade.setText(null);
    }
    
     public void adicionar(LivroDTO livro) {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bibliotecaProjeto", "root", "gaby2008")) {

            String sql = "INSERT INTO livros (titulo, autor, ano_publicacao, genero, quantidade) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, livro.getTitulo());
            pst.setString(2, livro.getAutor());
            pst.setInt(3, livro.getAno_publicacao());
            pst.setString(4, livro.getGenero());
            pst.setInt(5, livro.getQuantidade());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Livro adicionado com sucesso!\n\n"
                    + "Título: " + livro.getTitulo() + "\n"
                    + "Autor: " + livro.getAutor() + "\n"
                    + "Ano: " + livro.getAno_publicacao() + "\n"
                    + "Gênero: " + livro.getGenero() + "\n"
                    + "Quantidade: " + livro.getQuantidade()
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao adicionar livro: " + e.getMessage());
        }
    }
     
     public LivroDTO pesquisarPorTitulo(String tituloPesquisa) {
        LivroDTO livro = null;

        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bibliotecaProjeto", "root", "gaby2008")) {

            String sql = "SELECT * FROM livros WHERE titulo LIKE ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + tituloPesquisa + "%");

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                livro = new LivroDTO();
                livro.setId_livro(rs.getInt("id_livro"));
                livro.setTitulo(rs.getString("titulo"));
                livro.setAutor(rs.getString("autor"));
                livro.setAno_publicacao(rs.getInt("ano_publicacao"));
                livro.setGenero(rs.getString("genero"));
                livro.setQuantidade(rs.getInt("quantidade"));
            }

            rs.close();
            pst.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro na pesquisa: " + e.getMessage());
        }

        return livro;
    }
}



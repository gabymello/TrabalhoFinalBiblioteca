
package DAO;

import DTO.UsuarioDTO;
import VIEW.TelaPrincipal;
import VIEW.TelaUsuario;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class UsuarioDAO {

    Connection conexao = null;
    PreparedStatement pst = null;
    ResultSet rs = null;
    
    public void logar(UsuarioDTO objusuarioDTO) {
        String sql = "select * from tb_usuarios where login = ? and senha = ?";
        conexao = ConexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, objusuarioDTO.getLogin_usuario());
            pst.setString(2, objusuarioDTO.getSenha_usuario());
            pst.setString(2, objusuarioDTO.getSenha_usuario());

            rs = pst.executeQuery();
            if (rs.next()) {
                String perfil = rs.getString(5);
                System.out.println(perfil);

                if (perfil.equals("admin")) {
//                    TelaPrincipal principal = new TelaPrincipal();;
//                    principal.setVisible(true);
                    //TelaPrincipal.MenuRel.setEnabled(true);
                   // TelaPrincipal.subMenuUsuarios.setEnabled(true);
                   // TelaPrincipal.lblUsuarioPrincipal.setText(rs.getString(2));
                  //  TelaPrincipal.lblUsuarioPrincipal.setForeground(Color.RED);
                    conexao.close();

                } else {
//                    TelaPrincipal principal = new TelaPrincipal();
//                    principal.setVisible(true);
                   // principal.lblUsuarioPrincipal.setText(rs.getString(2));
                   // TelaPrincipal.lblUsuarioPrincipal.setForeground(Color.BLUE);
                    conexao.close();

                }

            } else {
                JOptionPane.showMessageDialog(null, "Usuário e/ou senha invalidos");
            }

        } catch (Exception e) {      
            JOptionPane.showMessageDialog(null, "** tela Login ***" + e);

        }
    }

    //  INSERIR USUÁRIO
    public void inserirUsuario(UsuarioDTO objUsuarioDTO) {
        String sql = "INSERT INTO usuarios (nome, email, telefone, tipo) VALUES (?, ?, ?, ?)";
        conexao = ConexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, objUsuarioDTO.getNome());
            pst.setString(2, objUsuarioDTO.getEmail());
            pst.setString(3, objUsuarioDTO.getTelefone());

            int add = pst.executeUpdate();
            if (add > 0) {
                JOptionPane.showMessageDialog(null, "Usuário inserido com sucesso!");
                limparCampos();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir usuário: " + e);
        }
    }

    // PESQUISAR USUÁRIO
    public void pesquisarUsuario(UsuarioDTO objUsuarioDTO) {
        String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
        conexao = ConexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, objUsuarioDTO.getId_usuario());
            rs = pst.executeQuery();

            if (rs.next()) {
                TelaUsuario.txtNome.setText(rs.getString("nome"));
                TelaUsuario.txtEmail.setText(rs.getString("email"));
                TelaUsuario.txtTelefone.setText(rs.getString("telefone"));
            } else {
                JOptionPane.showMessageDialog(null, "Usuário não encontrado!");
                limparCampos();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao pesquisar usuário: " + e);
        }
    }

    //  EDITAR USUÁRIO
    public void editarUsuario(UsuarioDTO objUsuarioDTO) {
        String sql = "UPDATE usuarios SET nome = ?, email = ?, telefone = ?, tipo = ? WHERE id_usuario = ?";
        conexao = ConexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, objUsuarioDTO.getNome());
            pst.setString(2, objUsuarioDTO.getEmail());
            pst.setString(3, objUsuarioDTO.getTelefone());
            pst.setInt(5, objUsuarioDTO.getId_usuario());

            int add = pst.executeUpdate();
            if (add > 0) {
                JOptionPane.showMessageDialog(null, "Usuário atualizado com sucesso!");
                limparCampos();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao editar usuário: " + e);
        }
    }

    //  EXCLUIR USUÁRIO
    public void excluirUsuario(UsuarioDTO objUsuarioDTO) {
        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
        conexao = ConexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, objUsuarioDTO.getId_usuario());
            int deletado = pst.executeUpdate();

            if (deletado > 0) {
                JOptionPane.showMessageDialog(null, "Usuário excluído com sucesso!");
                limparCampos();
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir usuário: " + e);
        }
    }
    
    

    // LIMPAR CAMPOS
    public void limparCampos() {
        TelaUsuario.txtNome.setText(null);
        TelaUsuario.txtEmail.setText(null);
        TelaUsuario.txtTelefone.setText(null);

    }
    
    
// Adicionar
  public void adicionar(UsuarioDTO usuario) {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bibliotecaProjeto", "root", "gaby2008")) {

            String sql = "INSERT INTO usuarios (nome, email, telefone, tipo) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, usuario.getNome());
            pst.setString(2, usuario.getEmail());
            pst.setString(3, usuario.getTelefone());
            pst.setString(4, usuario.getTipo());

            pst.executeUpdate();
            JOptionPane.showMessageDialog(null, "Usuário adicionado com sucesso!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao adicionar usuário: " + e.getMessage());
        }
    }
  
  //Usuario Pesquisar
  public UsuarioDTO pesquisarPorId(int id_usuario) {
    UsuarioDTO usuario = null;

    try (Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/bibliotecaProjeto", "root", "gaby2008")) {

        String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setInt(1, id_usuario);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            usuario = new UsuarioDTO();
            usuario.setId_usuario(rs.getInt("id_usuario"));
            usuario.setNome(rs.getString("nome"));
            usuario.setEmail(rs.getString("email"));
            usuario.setTelefone(rs.getString("telefone"));
            usuario.setTipo(rs.getString("tipo"));
        }

        rs.close();
        pst.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Erro na pesquisa: " + e.getMessage());
    }

    return usuario;
}
}



    


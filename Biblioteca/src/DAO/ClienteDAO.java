package DAO;

import DTO.ClienteDTO;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ClienteDAO {

    Connection conn;
    PreparedStatement pstm;
    ResultSet rs;

    // MÉTODO INSERIR
    public void cadastrarCliente(ClienteDTO objClienteDTO) {
        String sql = "INSERT INTO clientes (nome, cpf, email, endereco, telefone) VALUES (?, ?, ?, ?, ?)";

        conn = ConexaoDAO.conector();

        try {
            pstm = conn.prepareStatement(sql);
            pstm.setString(1, objClienteDTO.getNome());
            pstm.setString(2, objClienteDTO.getCpf());
            pstm.setString(3, objClienteDTO.getEmail());
            pstm.setString(4, objClienteDTO.getEndereco());
            pstm.setString(5, objClienteDTO.getTelefone());

            pstm.execute();
            pstm.close();

            JOptionPane.showMessageDialog(null, "Cliente cadastrado com sucesso!");

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar cliente: " + erro.getMessage());
        }
    }

    // MÉTODO LISTAR
    public List<ClienteDTO> listarClientes() {
        List<ClienteDTO> lista = new ArrayList<>();
        String sqlSelect = "SELECT * FROM clientes";

        try (Connection conn = ConexaoDAO.conector();
                PreparedStatement pst = conn.prepareStatement(sqlSelect);
                ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                ClienteDTO cliente = new ClienteDTO();
                cliente.setIdCliente(rs.getInt("id_cliente"));
                cliente.setNome(rs.getString("nome"));
                cliente.setCpf(rs.getString("cpf"));
                cliente.setTelefone(rs.getString("telefone"));
                cliente.setEmail(rs.getString("email"));
                cliente.setEndereco(rs.getString("endereco"));
                lista.add(cliente);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar clientes: " + e.getMessage());
        }

        return lista;
    }

    // MÉTODO PESQUISAR (por nome ou ID)
    public ResultSet pesquisarCliente(String nomeOuId) {
        conn = ConexaoDAO.conector();
        String sql = "SELECT * FROM clientes WHERE nome LIKE ? OR id_cliente = ?";

        try {
            pstm = conn.prepareStatement(sql);
            pstm.setString(1, "%" + nomeOuId + "%");

            try {
                pstm.setInt(2, Integer.parseInt(nomeOuId));
            } catch (NumberFormatException e) {
                pstm.setInt(2, -1); // Caso não seja número, não dá erro
            }

            rs = pstm.executeQuery();
            return rs;

        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao pesquisar cliente: " + erro.getMessage());
            return null;
        }
    }
}

package model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.example.orderup.modelDominio.Pedido;

public class PedidoDao {

    private Connection conexao;

    public PedidoDao(Connection conexao) {
        this.conexao = conexao;
    }

    public boolean inserirPedido(Pedido pedido) {
        String sql = "INSERT INTO Pedido (Status, fk_Garcom_Cpf, fk_Mesa_NumeroMesa, ValorTotal, data) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, pedido.getStatus());
            stmt.setString(2, pedido.getFk_Garcom_Cpf());
            stmt.setInt(3, pedido.getFk_Mesa_NumeroMesa());
            stmt.setDouble(4, pedido.getValorTotal());
            stmt.setDate(5, Date.valueOf(pedido.getData()));

            stmt.execute();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir pedido: " + e.getMessage());
            return false;
        }
    }

    public List<Pedido> listarPedidos() {
        String sql = "SELECT * FROM Pedido ORDER BY idPedido DESC";
        List<Pedido> listaPedidos = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int idPedido = rs.getInt("idPedido");
                String status = rs.getString("Status");
                String fk_Garcom_Cpf = rs.getString("fk_Garcom_Cpf");
                int fk_Mesa_NumeroMesa = rs.getInt("fk_Mesa_NumeroMesa");
                double valorTotal = rs.getDouble("ValorTotal");
                LocalDate data = rs.getDate("data").toLocalDate();

                Pedido pedido = new Pedido(status, fk_Garcom_Cpf, idPedido, fk_Mesa_NumeroMesa, valorTotal, data);
                listaPedidos.add(pedido);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar pedidos: " + e.getMessage());
        }

        return listaPedidos;
    }

    public boolean atualizarStatus(int idPedido, String novoStatus) {
        String sql = "UPDATE Pedido SET Status = ? WHERE idPedido = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, novoStatus);
            stmt.setInt(2, idPedido);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar status: " + e.getMessage());
            return false;
        }
    }

    public boolean atualizarValorTotal(int idPedido, double novoValorTotal) {
        String sql = "UPDATE Pedido SET ValorTotal = ? WHERE idPedido = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setDouble(1, novoValorTotal);
            stmt.setInt(2, idPedido);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar valor total: " + e.getMessage());
            return false;
        }
    }
}

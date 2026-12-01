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

/**
 * Executa operações de criação, consulta e atualização dos pedidos e de seus valores/status.
 */
public class PedidoDao {

    private Connection conexao;

    public PedidoDao(Connection conexao) {
        this.conexao = conexao;
    }

    // Insere um pedido e retorna o identificador gerado pelo banco de dados.
    public int inserirPedidoRetornandoId(Pedido pedido) {
        String sqlBuscarAdmin = "SELECT g.fk_Administrador_IdAdm FROM Garcom g WHERE g.cpf = ?";
        String sqlProximoNumero = "SELECT COALESCE(MAX(p.NumeroPedido), 0) + 1 AS proximo "
                + "FROM Pedido p "
                + "JOIN Garcom g ON p.fk_Garcom_Cpf = g.cpf "
                + "WHERE g.fk_Administrador_IdAdm = ?";
        String sqlInserir = "INSERT INTO Pedido (Status, fk_Garcom_Cpf, fk_Mesa_NumeroMesa, ValorTotal, data, NumeroPedido) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            int idAdmin;
            try (PreparedStatement stmt = conexao.prepareStatement(sqlBuscarAdmin)) {
                stmt.setString(1, pedido.getFk_Garcom_Cpf());
                try (ResultSet rs = stmt.executeQuery()) {
                    if (!rs.next()) {
                        System.err.println("Erro ao inserir pedido: garçom não encontrado.");
                        return -1;
                    }
                    idAdmin = rs.getInt("fk_Administrador_IdAdm");
                }
            }

            int proximoNumero;
            try (PreparedStatement stmt = conexao.prepareStatement(sqlProximoNumero)) {
                stmt.setInt(1, idAdmin);
                try (ResultSet rs = stmt.executeQuery()) {
                    rs.next();
                    proximoNumero = rs.getInt("proximo");
                }
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sqlInserir, java.sql.Statement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, pedido.getStatus());
                stmt.setString(2, pedido.getFk_Garcom_Cpf());
                stmt.setInt(3, pedido.getFk_Mesa_NumeroMesa());
                stmt.setDouble(4, pedido.getValorTotal());
                stmt.setDate(5, Date.valueOf(pedido.getData()));
                stmt.setInt(6, proximoNumero);

                int linhasAfetadas = stmt.executeUpdate();
                if (linhasAfetadas > 0) {
                    try (ResultSet rs = stmt.getGeneratedKeys()) {
                        if (rs.next()) {
                            return rs.getInt(1); // retorna o idPedido gerado (chave interna)
                        }
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao inserir pedido: " + e.getMessage());
        }

        return -1; // erro
    }

    // Persiste o pedido recebido no banco de dados.
    public boolean inserirPedido(Pedido pedido) {
        String sqlBuscarAdmin = "SELECT g.fk_Administrador_IdAdm FROM Garcom g WHERE g.cpf = ?";
        String sqlProximoNumero = "SELECT COALESCE(MAX(p.NumeroPedido), 0) + 1 AS proximo "
                + "FROM Pedido p "
                + "JOIN Garcom g ON p.fk_Garcom_Cpf = g.cpf "
                + "WHERE g.fk_Administrador_IdAdm = ?";
        String sqlInserir = "INSERT INTO Pedido (Status, fk_Garcom_Cpf, fk_Mesa_NumeroMesa, ValorTotal, data, NumeroPedido) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            int idAdmin;
            try (PreparedStatement stmt = conexao.prepareStatement(sqlBuscarAdmin)) {
                stmt.setString(1, pedido.getFk_Garcom_Cpf());
                try (ResultSet rs = stmt.executeQuery()) {
                    if (!rs.next()) {
                        System.err.println("Erro ao inserir pedido: garçom não encontrado.");
                        return false;
                    }
                    idAdmin = rs.getInt("fk_Administrador_IdAdm");
                }
            }

            int proximoNumero;
            try (PreparedStatement stmt = conexao.prepareStatement(sqlProximoNumero)) {
                stmt.setInt(1, idAdmin);
                try (ResultSet rs = stmt.executeQuery()) {
                    rs.next();
                    proximoNumero = rs.getInt("proximo");
                }
            }

            try (PreparedStatement stmt = conexao.prepareStatement(sqlInserir)) {
                stmt.setString(1, pedido.getStatus());
                stmt.setString(2, pedido.getFk_Garcom_Cpf());
                stmt.setInt(3, pedido.getFk_Mesa_NumeroMesa());
                stmt.setDouble(4, pedido.getValorTotal());
                stmt.setDate(5, Date.valueOf(pedido.getData()));
                stmt.setInt(6, proximoNumero);
                stmt.execute();
                return true;
            }

        } catch (SQLException e) {
            System.err.println("Erro ao inserir pedido: " + e.getMessage());
            return false;
        }
    }

    /* public List<Pedido> listarPedidos() {
        String sql = "SELECT * FROM Pedido ORDER BY idPedido DESC";
        List<Pedido> listaPedidos = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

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
    }*/
    public List<Pedido> listarPedidos(int idAdmin) {
        String sql = "SELECT p.* FROM Pedido p "
                + "JOIN Garcom g ON p.fk_Garcom_Cpf = g.cpf "
                + "WHERE g.fk_Administrador_IdAdm = ? "
                + "ORDER BY p.idPedido DESC";

        List<Pedido> listaPedidos = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idAdmin);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int idPedido = rs.getInt("idPedido");
                    String status = rs.getString("Status");
                    String fk_Garcom_Cpf = rs.getString("fk_Garcom_Cpf");
                    int fk_Mesa_NumeroMesa = rs.getInt("fk_Mesa_NumeroMesa");
                    double valorTotal = rs.getDouble("ValorTotal");
                    LocalDate data = rs.getDate("data").toLocalDate();
                    int numeroPedido = rs.getInt("NumeroPedido");

                    listaPedidos.add(new Pedido(status, fk_Garcom_Cpf, idPedido, fk_Mesa_NumeroMesa, valorTotal, data, numeroPedido));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar pedidos: " + e.getMessage());
        }

        return listaPedidos;
    }

    // Atualiza o status do pedido identificado.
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

    // Define o valor total do pedido com o novo valor informado.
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

    // Consulta os pedidos associados ao CPF do garçom informado.
    public List<Pedido> listarPedidosPorGarcom(String cpfGarcom) {
        String sql = "SELECT * FROM Pedido WHERE fk_Garcom_Cpf = ? ORDER BY idPedido DESC";
        List<Pedido> lista = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cpfGarcom);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int idPedido = rs.getInt("idPedido");
                    String status = rs.getString("Status");
                    int fk_Mesa = rs.getInt("fk_Mesa_NumeroMesa");
                    double valorTotal = rs.getDouble("ValorTotal");
                    LocalDate data = rs.getDate("data").toLocalDate();
                    int numeroPedido = rs.getInt("NumeroPedido");

                    lista.add(new Pedido(status, cpfGarcom, idPedido, fk_Mesa, valorTotal, data, numeroPedido));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar pedidos do garçom: " + e.getMessage());
        }
        return lista;
    }

    // Acrescenta o valor informado ao total já registrado para o pedido.
    public boolean somarValorTotal(int idPedido, double valorAdicional) {
        String sql = "UPDATE Pedido SET ValorTotal = ValorTotal + ? WHERE idPedido = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setDouble(1, valorAdicional);
            stmt.setInt(2, idPedido);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao somar valor total: " + e.getMessage());
            return false;
        }
    }
}

package model;

import com.example.orderup.modelDominio.Administrador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.example.orderup.modelDominio.Mesa;

/**
 * Executa operações de cadastro, consulta, atualização de disponibilidade e remoção de mesas.
 */
public class MesaDao {

    private Connection conexao;

    public MesaDao(Connection conexao) {
        this.conexao = conexao;
    }

    // Cadastra uma nova mesa no banco de dados.
    public boolean inserirMesa(Mesa mesa) {
        if (mesa == null || mesa.getAdministrador() == null) {
            System.err.println("Erro ao inserir mesa: Objeto mesa ou Administrador está nulo.");
            return false;
        }

        String sql = "INSERT INTO Mesa (NumeroMesa, disponibilidade, fk_Administrador_IdAdm) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, mesa.getNumeroMesa());
            stmt.setInt(2, mesa.getDisponibilidade());
            stmt.setInt(3, mesa.getAdministrador().getId());
            stmt.execute();

            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao inserir mesa: " + e.getMessage());
            return false;
        }
    }

  // Consulta as mesas vinculadas ao administrador informado.
  public List<Mesa> listarMesas(int idAdmin) {
    String sql = "SELECT * FROM Mesa WHERE fk_Administrador_IdAdm = ? ORDER BY NumeroMesa ASC";
    List<Mesa> listaMesas = new ArrayList<>();
    try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
        stmt.setInt(1, idAdmin);
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                int numero = rs.getInt("NumeroMesa");
                int disponibilidade = rs.getInt("disponibilidade");

                Administrador admin = new Administrador(idAdmin); // usa o construtor Administrador(int id)
                listaMesas.add(new Mesa(numero, disponibilidade, admin));
            }
        }
    } catch (SQLException e) {
        System.err.println("Erro ao listar mesas: " + e.getMessage());
    }
    return listaMesas;
}

 // Atualiza a situação de disponibilidade da mesa indicada.
 public boolean atualizarDisponibilidade(int numero, int novaDisponibilidade, int idAdmin) {
    String sql = "UPDATE Mesa SET disponibilidade = ? WHERE NumeroMesa = ? AND fk_Administrador_IdAdm = ?";

    try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
        stmt.setInt(1, novaDisponibilidade);
        stmt.setInt(2, numero);
        stmt.setInt(3, idAdmin);

        int linhasAfetadas = stmt.executeUpdate();
        return linhasAfetadas > 0;

    } catch (SQLException e) {
        System.err.println("Erro ao atualizar status da mesa: " + e.getMessage());
        return false;
    }
}

    // Remove do banco de dados a mesa recebida.
    public boolean deletarMesa(Mesa mesa) {
        if (mesa == null || mesa.getAdministrador() == null) {
            System.err.println("Erro ao deletar mesa: Objeto mesa ou Administrador está nulo.");
            return false;
        }

        String sqlDelete = "DELETE FROM Mesa WHERE NumeroMesa = ? AND fk_Administrador_IdAdm = ?";
        String sqlReordenar = "UPDATE Mesa SET NumeroMesa = NumeroMesa - 1 WHERE NumeroMesa > ? AND fk_Administrador_IdAdm = ? ORDER BY NumeroMesa ASC";

        try {
            conexao.setAutoCommit(false);

            try (PreparedStatement stmtDelete = conexao.prepareStatement(sqlDelete)) {
                stmtDelete.setInt(1, mesa.getNumeroMesa());
                stmtDelete.setInt(2, mesa.getAdministrador().getId());
                stmtDelete.executeUpdate();
            }

            try (PreparedStatement stmtReordenar = conexao.prepareStatement(sqlReordenar)) {
                stmtReordenar.setInt(1, mesa.getNumeroMesa());
                stmtReordenar.setInt(2, mesa.getAdministrador().getId());
                stmtReordenar.executeUpdate();
            }

            conexao.commit();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao deletar mesa: " + e.getMessage());
            try {
                conexao.rollback();
            } catch (SQLException ex) {
                System.err.println("Erro ao realizar rollback: " + ex.getMessage());
            }
            return false;
        } finally {
            try {
                conexao.setAutoCommit(true);
            } catch (SQLException e) {
                System.err.println("Erro ao restaurar autoCommit: " + e.getMessage());
            }
        }
    }
}
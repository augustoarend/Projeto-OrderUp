package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.example.orderup.modelDominio.Mesa;

public class MesaDao {
    
    private Connection conexao;

    public MesaDao(Connection conexao) {
        this.conexao = conexao;
    }

    public boolean inserirMesa(Mesa mesa) {
        String sql = "INSERT INTO mesa (NumeroMesa, Disponibilidade) VALUES (?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, mesa.getNumeroMesa());
            stmt.setInt(2, mesa.getDisponibilidade());

            stmt.execute();
            return true; 
            
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar mesa: " + e.getMessage());
            return false;
        }
    }

    public List<Mesa> listarMesas() {
        String sql = "SELECT * FROM mesa ORDER BY NumeroMesa ASC";
        List<Mesa> listaMesas = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int numero = rs.getInt("NumeroMesa");
                int disponibilidade = rs.getInt("Disponibilidade"); 
                
                Mesa mesa = new Mesa(numero, disponibilidade);
                listaMesas.add(mesa);
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao listar mesas: " + e.getMessage());
        }
        
        return listaMesas;
    }

    public boolean atualizarDisponibilidade(int numero, int novaDisponibilidade) { 
        String sql = "UPDATE mesa SET Disponibilidade = ? WHERE NumeroMesa = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, novaDisponibilidade); 
            stmt.setInt(2, numero);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0; 
            
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar status da mesa: " + e.getMessage());
            return false;
        }
    }
    public boolean deletarMesa(Mesa mesa){
    String sql = "DELETE FROM mesa WHERE NumeroMesa = ?";
     try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, mesa.getNumeroMesa());
            stmt.execute();
            System.out.println("Mesa Excluida com sucesso!");
            return true;
     }
     catch(SQLException e){
     e.printStackTrace();
     return false;
     }
     }
    }

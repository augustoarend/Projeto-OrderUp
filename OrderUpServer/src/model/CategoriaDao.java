package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.example.orderup.modelDominio.Categoria;

public class CategoriaDao {
    
    private Connection conexao;

    public CategoriaDao(Connection conexao) {
        this.conexao = conexao;
    }

   public boolean inserirCategoria(Categoria categoria) {
        String sql = "INSERT INTO Categoria (NomeCategoria) VALUES (?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, categoria.getNomeCategoria());

            stmt.execute();
            return true; 
            
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar categoria: " + e.getMessage());
            return false;
        }
    }

    public List<Categoria> listarCategorias() {
        String sql = "SELECT * FROM Categoria ORDER BY nomeCategoria ASC";
        List<Categoria> listaCategorias = new ArrayList<>();

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int idCategoria = rs.getInt("idCategoria");
                String nomeCategoria = rs.getString("nomeCategoria");
                
                Categoria categoria = new Categoria(nomeCategoria, idCategoria);
                listaCategorias.add(categoria);
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao listar categorias: " + e.getMessage());
        }
        
        return listaCategorias;
    }

    public boolean excluirCategoria(int idCategoria) {
        String sql = "DELETE FROM Categoria WHERE idCategoria = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idCategoria);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao excluir categoria: " + e.getMessage());
            return false;
        }
    }
}
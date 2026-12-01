package view;

import com.example.orderup.modelDominio.Administrador;
import controller.ConexaoController;

public class OrderUpMain {

    public static ConexaoController conexaoCliente;
    public static Administrador administradorLogado;

    public static void main(String[] args) {

        try {

            // Pega a instância única do ConexaoController
            conexaoCliente = ConexaoController.getInstance();

            // Conecta ao servidor
            boolean conectado =
                    conexaoCliente.conectar("localhost", 12345);

            if (!conectado) {

                System.out.println(
                        "Não foi possível conectar ao servidor."
                );

                return;
            }

            System.out.println(
                    "Cliente conectado ao servidor!"
            );

            // Abre a tela de login
            loginAdmin login = new loginAdmin();
            login.setVisible(true);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}

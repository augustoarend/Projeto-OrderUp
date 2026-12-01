
package view;

import com.example.orderup.modelDominio.Administrador;
import controller.ConexaoController;

/**
 * Ponto de entrada do cliente OrderUp; inicia a interface e mantém as informações da sessão do administrador.
 */
public class OrderUpMain {

    public static ConexaoController conexaoCliente;
    public static Administrador administradorLogado;

    // Ponto de entrada desta classe; configura a inicialização da aplicação ou da janela.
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
            telaAdmOuCozinha login = new telaAdmOuCozinha();
            login.setVisible(true);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
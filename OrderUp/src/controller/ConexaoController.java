package controller;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 * Centraliza a comunicação do cliente com o servidor OrderUp por meio de socket e troca de objetos serializados.
 */
public class ConexaoController {

    private static ConexaoController instancia;
    
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    
    public ConexaoController(ObjectInputStream in, ObjectOutputStream out) {
        this.in = in;
        this.out = out;
    }

    private ConexaoController() {}

    // Retorna a instância compartilhada da classe, criando-a na primeira chamada quando necessário.
    public static ConexaoController getInstance() {
        if (instancia == null) {
            instancia = new ConexaoController();
        }
        return instancia;
    }

    // Abre a conexão de rede com o servidor usando o endereço IP e a porta informados.
    public boolean conectar(String ip, int porta) {
        try {
            socket = new Socket(ip, porta);
            
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());
            
            System.out.println("Conectado ao servidor OrderUp com sucesso!");
            return true;
        } catch (IOException e) {
            System.err.println("Erro ao conectar ao servidor: " + e.getMessage());
            return false;
        }
    }

    // Envia ao servidor o objeto que representa a operação solicitada pelo cliente.
    public void enviarRequisicao(Object requisicao) {
        try {
            if (out != null) {
                out.writeObject(requisicao);
                out.flush();
            }
        } catch (IOException e) {
            System.err.println("Erro ao enviar dados: " + e.getMessage());
        }
    }

    // Aguarda e retorna o objeto de resposta enviado pelo servidor.
    public Object receberResposta() {
        try {
            if (in != null) {
                return in.readObject();
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao ler dados do servidor: " + e.getMessage());
        }
        return null;
    }

    // Fecha os fluxos de entrada e saída e encerra o socket da conexão.
    public void desconectar() {
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null && !socket.isClosed()) socket.close();
            System.out.println("Conexão com o servidor encerrada.");
        } catch (IOException e) {
            System.err.println("Erro ao fechar a conexão: " + e.getMessage());
        }
    }
    
    // Verifica se existe um socket conectado e ainda não encerrado.
    public boolean isConectado() {
        return socket != null && socket.isConnected() && !socket.isClosed();
    }
}
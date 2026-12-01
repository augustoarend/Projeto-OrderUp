package view;

import controller.TratarCliente;
import java.net.ServerSocket;
import java.net.Socket;

public class Principal {

    public static void main(String[] args) {
        try {
            ServerSocket servidor = new ServerSocket(12345);
            System.out.println("Servidor OrderUp iniciado e aguardando conexoes na porta 12345...");

            while (true) {
                Socket cliente = servidor.accept();
                System.out.println("Novo cliente conectado: " + cliente.getInetAddress().getHostAddress());
                
                TratarCliente tc = new TratarCliente(cliente);
                tc.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        
    }
}

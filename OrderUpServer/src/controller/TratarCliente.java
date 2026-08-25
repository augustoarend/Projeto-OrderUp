package controller;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.sql.Connection;
import java.util.List;
import factory.Conexao;
import model.AdministradorDao;
import model.CategoriaDao;
import model.GarcomDao;
import model.MesaDao;
import model.PedidoDao;
import model.ProdutoDao;
import com.example.orderup.modelDominio.Administrador;
import com.example.orderup.modelDominio.Categoria;
import com.example.orderup.modelDominio.Garcom;
import com.example.orderup.modelDominio.Mesa;
import com.example.orderup.modelDominio.Pedido;
import com.example.orderup.modelDominio.Produto;

public class TratarCliente extends Thread {

    private Socket socket;
    private ObjectInputStream in;
    private ObjectOutputStream out;

    public TratarCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());

            Connection conexao = Conexao.getConexao();
            String comando;

            while ((comando = (String) in.readObject()) != null) {

                switch (comando) {
                    case "loginAdmin": {
                        Administrador admin = (Administrador) in.readObject();
                        AdministradorDao adminDao = new AdministradorDao(conexao);
                        boolean logou = adminDao.login(admin.getEmail(), admin.getSenha());
                        out.writeObject(logou);
                        break;
                    }
                    case "loginGarcom": {
                        Garcom garcom = (Garcom) in.readObject();
                        GarcomDao garcomDao = new GarcomDao(conexao);
                        boolean logou = garcomDao.login(garcom.getCpf(), garcom.getSenha());
                        out.writeObject(logou);
                        break;
                    }
                    case "listarMesas": {
                        System.out.println("Recebi comando: listarMesas");

                        MesaDao mesaDao = new MesaDao(conexao);

                        List<Mesa> listaMesas = mesaDao.listarMesas();

                        System.out.println("Mesas encontradas: " + listaMesas.size());

                        out.writeObject(listaMesas);
                        out.flush();

                        break;
                    }
                    case "inserirMesa": {
                        Mesa mesa = (Mesa) in.readObject();
                        MesaDao mesaDao = new MesaDao(conexao);
                        boolean sucesso = mesaDao.inserirMesa(mesa);
                        out.writeObject(sucesso);
                        break;
                    }
                    case "atualizarMesa": {
                        Mesa mesa = (Mesa) in.readObject();
                        MesaDao mesaDao = new MesaDao(conexao);
                        boolean sucesso = mesaDao.atualizarDisponibilidade(mesa.getNumeroMesa(), mesa.getDisponibilidade());
                        out.writeObject(sucesso);
                        break;
                    }
                    case "excluirMesa": {
                        Mesa mesa = (Mesa) in.readObject();
                        MesaDao mesaDao = new MesaDao(conexao);
                        boolean sucesso = mesaDao.deletarMesa(mesa);
                        out.writeObject(sucesso);
                        break;
                    }
                    case "listarProdutos": {
                        ProdutoDao produtoDao = new ProdutoDao(conexao);
                        List<Produto> listaProdutos = produtoDao.listarProdutos();
                        out.writeObject(listaProdutos);
                        break;
                    }
                    case "inserirProduto": {
                        Produto produto = (Produto) in.readObject();
                        ProdutoDao produtoDao = new ProdutoDao(conexao);
                        boolean sucesso = produtoDao.inserirProduto(produto);
                        out.writeObject(sucesso);
                        break;
                    }
                    case "listarCategorias": {
                        CategoriaDao categoriaDao = new CategoriaDao(conexao);
                        List<Categoria> listaCategorias = categoriaDao.listarCategorias();
                        out.writeObject(listaCategorias);
                        break;
                    }
                    case "inserirPedido": {
                        Pedido pedido = (Pedido) in.readObject();
                        PedidoDao pedidoDao = new PedidoDao(conexao);
                        boolean sucesso = pedidoDao.inserirPedido(pedido);
                        out.writeObject(sucesso);
                        break;
                    }
                    case "buscarNomePorCpf": {
                        String cpf = (String) in.readObject();
                        GarcomDao garcomDao = new GarcomDao(conexao);
                        String nome = garcomDao.buscarNomePorCpf(cpf);
                        out.writeObject(nome);
                        break;
                    }
                    case "listarGarcons": {
                        GarcomDao garcomDao = new GarcomDao(conexao);
                        List<Garcom> listaGarcons = garcomDao.listarGarcons();
                        out.writeObject(listaGarcons);
                        break;
                    }
                    case "inserirGarcom": {
                        Garcom garcom = (Garcom) in.readObject();
                        GarcomDao garcomDao = new GarcomDao(conexao);
                        boolean sucesso = garcomDao.inserirGarcom(garcom);
                        out.writeObject(sucesso);
                        break;
                    }
                    case "atualizarGarcom": {
                        Garcom garcom = (Garcom) in.readObject();
                        GarcomDao garcomDao = new GarcomDao(conexao);
                        boolean sucesso = garcomDao.atualizarGarcom(garcom);
                        out.writeObject(sucesso);
                        break;
                    }
                    case "excluirGarcom": {
                        String cpf = (String) in.readObject();
                        GarcomDao garcomDao = new GarcomDao(conexao);
                        boolean sucesso = garcomDao.excluirGarcom(cpf);
                        out.writeObject(sucesso);
                        break;
                    }
                    default: {
                        out.writeObject("Comando não reconhecido");
                        break;
                    }
                }
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        } finally {
            try {
                if (in != null) {
                    in.close();
                }
                if (out != null) {
                    out.close();
                }
                if (socket != null) {
                    socket.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}

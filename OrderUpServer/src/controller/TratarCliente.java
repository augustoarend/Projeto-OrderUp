package controller;

import java.io.EOFException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.net.SocketException;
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
import com.example.orderup.modelDominio.PedidoProduto;
import com.example.orderup.modelDominio.Produto;
import model.PedidoProdutoDao;

/**
 * Thread responsável por atender um cliente conectado, receber suas requisições e encaminhá-las às operações correspondentes do servidor.
 */
public class TratarCliente extends Thread {

    private Socket socket;
    private ObjectInputStream in;
    private ObjectOutputStream out;

    public TratarCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    // Executa o ciclo de atendimento da thread, processando a comunicação com o cliente conectado.
    public void run() {
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());

            Connection conexao = Conexao.getConexao();
            String comando;

            while ((comando = (String) in.readObject()) != null) {

                switch (comando) {
                    case "loginAdmin": {
                        Administrador admin = (Administrador) in.readObject();
                        AdministradorDao adminDao = new AdministradorDao(conexao);
                        Administrador adminLogado = adminDao.login(admin.getEmail(), admin.getSenha());
                        out.writeObject(adminLogado);
                        out.flush();
                        break;
                    }
                    case "cadastrarAdmin": {
                        Administrador admin = (Administrador) in.readObject();
                        AdministradorDao adminDao = new AdministradorDao(conexao);
                        boolean sucesso = adminDao.inserirAdministrador(admin);
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }
                    case "loginGarcom": {
                        Garcom garcom = (Garcom) in.readObject();
                        GarcomDao garcomDao = new GarcomDao(conexao);
                        boolean logou = garcomDao.login(garcom.getCpf(), garcom.getSenha());
                        out.writeObject(logou);
                        out.flush();
                        break;
                    }
                    case "listarGarcons": {
                        int idAdmin = (int) in.readObject();
                        GarcomDao garcomDao = new GarcomDao(conexao);
                        List<Garcom> listaGarcons = garcomDao.listarGarcons(idAdmin);
                        out.writeObject(listaGarcons);
                        out.flush();
                        break;
                    }
                    case "inserirGarcom": {
                        Garcom garcom = (Garcom) in.readObject();
                        GarcomDao garcomDao = new GarcomDao(conexao);
                        boolean sucesso = garcomDao.inserirGarcom(garcom);
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }
                    case "atualizarGarcom": {
                        Garcom garcom = (Garcom) in.readObject();
                        GarcomDao garcomDao = new GarcomDao(conexao);
                        boolean sucesso = garcomDao.atualizarGarcom(garcom);
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }
                    case "excluirGarcom": {
                        String cpf = (String) in.readObject();
                        GarcomDao garcomDao = new GarcomDao(conexao);
                        boolean sucesso = garcomDao.excluirGarcom(cpf);
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }
                    case "listarMesas": {
                        int idAdmin = (int) in.readObject();
                        MesaDao mesaDao = new MesaDao(conexao);
                        List<Mesa> listaMesas = mesaDao.listarMesas(idAdmin);
                        out.writeObject(listaMesas);
                        out.flush();
                        break;
                    }
                    case "inserirMesa": {
                        Mesa mesa = (Mesa) in.readObject();
                        MesaDao mesaDao = new MesaDao(conexao);
                        boolean sucesso = mesaDao.inserirMesa(mesa);
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }
                    case "atualizarMesa": {
                        Mesa mesa = (Mesa) in.readObject();
                        MesaDao mesaDao = new MesaDao(conexao);
                        boolean sucesso = mesaDao.atualizarDisponibilidade(
                                mesa.getNumeroMesa(),
                                mesa.getDisponibilidade(),
                                mesa.getAdministrador().getId()
                        );
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }
                    case "excluirMesa": {
                        Mesa mesa = (Mesa) in.readObject();
                        MesaDao mesaDao = new MesaDao(conexao);
                        boolean sucesso = mesaDao.deletarMesa(mesa);
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }
                    case "listarProdutos": {
                        int idAdmin = (int) in.readObject();
                        ProdutoDao produtoDao = new ProdutoDao(conexao);
                        List<Produto> listaProdutos = produtoDao.listarProdutos(idAdmin);
                        out.writeObject(listaProdutos);
                        out.flush();
                        break;
                    }
                    case "inserirProduto": {
                        Produto produto = (Produto) in.readObject();
                        ProdutoDao produtoDao = new ProdutoDao(conexao);
                        boolean sucesso = produtoDao.inserirProduto(produto);
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }
                    case "listarCategorias": {
                        int idAdmin = (int) in.readObject();
                        CategoriaDao categoriaDao = new CategoriaDao(conexao);
                        List<Categoria> listaCategorias = categoriaDao.listarCategorias(idAdmin);
                        out.writeObject(listaCategorias);
                        out.flush();
                        break;
                    }
                    case "inserirCategoria": {
                        Categoria categoria = (Categoria) in.readObject();
                        CategoriaDao categoriaDao = new CategoriaDao(conexao);
                        boolean sucesso = categoriaDao.inserirCategoria(categoria);
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }
                    case "excluirCategoria": {
                        Integer idCategoria = (Integer) in.readObject();
                        CategoriaDao categoriaDao = new CategoriaDao(conexao);
                        boolean sucesso = categoriaDao.excluirCategoria(idCategoria);
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }
                    case "listarPedidos": {
                        Integer idAdmin = (Integer) in.readObject();
                        PedidoDao pedidoDao = new PedidoDao(conexao);
                        List<Pedido> listaPedidos = pedidoDao.listarPedidos(idAdmin);
                        out.writeObject(listaPedidos);
                        out.flush();
                        break;
                    }
                    case "atualizarCategoria": {
                        Categoria categoria = (Categoria) in.readObject();
                        CategoriaDao categoriaDao = new CategoriaDao(conexao);
                        boolean sucesso = categoriaDao.atualizarCategoria(categoria);
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }
                    case "criarPedido": {
                        Pedido pedido = (Pedido) in.readObject();
                        @SuppressWarnings("unchecked")
                        List<PedidoProduto> itens = (List<PedidoProduto>) in.readObject();

                        int idAdmin = (int) in.readObject();
                        PedidoDao pedidoDao = new PedidoDao(conexao);
                        PedidoProdutoDao itemDao = new PedidoProdutoDao(conexao); //itemdao é um alias para nao precisar ficar chamando o PedidoProdutoDao
                        MesaDao mesaDao = new MesaDao(conexao);

                        int idPedidoGerado = pedidoDao.inserirPedidoRetornandoId(pedido);
                        boolean sucessoGeral = false;
                        if (idPedidoGerado > 0) {
                            sucessoGeral = true;
                            for (PedidoProduto item : itens) {
                                item.setFk_Pedido_IdPedido(idPedidoGerado);
                                boolean itemSalvo = itemDao.inserirPedidoProduto(item);
                                if (!itemSalvo) {
                                    sucessoGeral = false;
                                }
                            }
                            if (sucessoGeral) {
                                mesaDao.atualizarDisponibilidade(pedido.getFk_Mesa_NumeroMesa(), 0, idAdmin);// ocupa a mesa ao enviar o pedido
                            }
                        }
                        out.writeObject(sucessoGeral);
                        out.flush();
                        break;
                    }
                    case "buscarNomePorCpf": {
                        String cpf = (String) in.readObject();
                        GarcomDao garcomDao = new GarcomDao(conexao);
                        String nome = garcomDao.buscarNomePorCpf(cpf);
                        out.writeObject(nome);
                        out.flush();
                        break;
                    }
                    case "buscarIdAdminPorCpf": {
                        String cpf = (String) in.readObject();
                        GarcomDao garcomDao = new GarcomDao(conexao);
                        int idAdmin = garcomDao.buscarIdAdminPorCpf(cpf);
                        out.writeObject(idAdmin);
                        out.flush();
                        break;
                    }
                    case "atualizarProduto": {
                        Produto produto = (Produto) in.readObject();
                        ProdutoDao produtoDao = new ProdutoDao(conexao);
                        boolean sucesso = produtoDao.atualizarProduto(produto);
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }
                    case "excluirProduto": {
                        Integer idProduto = (Integer) in.readObject();
                        ProdutoDao produtoDao = new ProdutoDao(conexao);
                        boolean sucesso = produtoDao.excluirProduto(idProduto);
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }

                    case "listarItensPedido": {
                        Integer idPedido = (Integer) in.readObject();
                        PedidoProdutoDao pedidoProdutoDao = new PedidoProdutoDao(conexao);
                        List<PedidoProduto> itens = pedidoProdutoDao.listarPorPedidoComNome(idPedido);
                        out.writeObject(itens);
                        out.flush();
                        break;
                    }
                    case "atualizarStatusPedido": {
                        Integer idPedido = (Integer) in.readObject();
                        String novoStatus = (String) in.readObject();
                        PedidoDao pedidoDao = new PedidoDao(conexao);
                        boolean sucesso = pedidoDao.atualizarStatus(idPedido, novoStatus);
                        out.writeObject(sucesso);
                        out.flush();
                        break;
                    }
                    case "listarPedidosPorGarcom": {
                        String cpfGarcom = (String) in.readObject();
                        PedidoDao pedidoDao = new PedidoDao(conexao);
                        List<Pedido> lista = pedidoDao.listarPedidosPorGarcom(cpfGarcom);
                        out.writeObject(lista);
                        out.flush();
                        break;
                    }
                    case "adicionarItensAoPedido": {
                        int idPedido = (int) in.readObject();
                        @SuppressWarnings("unchecked")
                        List<PedidoProduto> novosItens = (List<PedidoProduto>) in.readObject();

                        PedidoDao pedidoDao = new PedidoDao(conexao);
                        PedidoProdutoDao itemDao = new PedidoProdutoDao(conexao);

                        // calcula o valor dos novos itens a seres adicionados
                        double totalAdicional = 0.0;
                        for (PedidoProduto item : novosItens) {
                            totalAdicional += item.getSubtotal();
                        }

                        // insere os produtos no pedido
                        boolean itensSalvos = itemDao.inserirItensAdicionais(idPedido, novosItens);

                        // soma o valor dos novos produtos ao valor total
                        boolean valorAtualizado = pedidoDao.somarValorTotal(idPedido, totalAdicional);

                        out.writeObject(itensSalvos && valorAtualizado);
                        out.flush();
                        break;
                    }
                    default: {
                        out.writeObject("Comando não reconhecido");
                        out.flush();
                        break;
                    }
                }
            }
        } catch (EOFException | SocketException e) {
            System.out.println("Cliente desconectado: " + socket.getInetAddress().getHostAddress());
        } catch (Exception e) {
            System.err.println("Erro inesperado ao tratar cliente:");
            e.printStackTrace();
        } finally {
            try {
                if (in != null) {
                    in.close();
                }
                if (out != null) {
                    out.close();
                }
                if (socket != null && !socket.isClosed()) {
                    socket.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

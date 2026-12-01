/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

/**
 *
 * @author aluno
 */
import controller.ConexaoController;
import com.example.orderup.modelDominio.Pedido;
import java.util.List;
import controller.ConexaoController;
import com.example.orderup.modelDominio.Pedido;
import com.example.orderup.modelDominio.PedidoProduto;
import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 * Implementa a funcionalidade pedidos do projeto OrderUp (cliente), reunindo os componentes e operações relacionados a essa responsabilidade.
 */
public class pedidos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(pedidos.class.getName());
    private javax.swing.DefaultListModel<String> modeloLista = new javax.swing.DefaultListModel<>();
    private javax.swing.Timer timerAtualizacao;
    private java.util.List<com.example.orderup.modelDominio.Pedido> pedidosAtuais = new java.util.ArrayList<>();
    private boolean modoAdmin = false; // false = cozinha (padrão), true = admin
    private javax.swing.JSpinner spinnerData;
    private javax.swing.JCheckBox chkTodosDias;
    private javax.swing.JLabel lblContagem;

    /**
     * Creates new form pedidos
     */
    public pedidos() {
        initComponents();

        painelPedidos.setLayout(new BoxLayout(painelPedidos, BoxLayout.Y_AXIS));
        painelPedidos.setBackground(Estilo.MARROM);
        painelPedidos.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        Estilo.montarListaComFiltro(this, "PEDIDOS", jScrollPane1, jButton1, criarBarraFiltro());

        carregarPedidos();

        timerAtualizacao = new javax.swing.Timer(5000, e -> carregarPedidos());
        timerAtualizacao.start();

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            // Trata o evento do ciclo de vida da janela.
            public void windowClosing(java.awt.event.WindowEvent e) {
                timerAtualizacao.stop();
            }
        });
    }

    public pedidos(boolean modoAdmin) {
        this();
        this.modoAdmin = modoAdmin;
        carregarPedidos();
    }
// Monta os componentes de interface usados para filtrar a listagem de pedidos.
private JPanel criarBarraFiltro() {
    JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
    barra.setBackground(Estilo.MARROM_ESCURO);
    barra.setBorder(BorderFactory.createEmptyBorder(0, 0, 14, 0));

    JLabel lblFiltro = new JLabel("Filtrar por dia:");
    Estilo.rotulos(lblFiltro);

    spinnerData = new JSpinner(new SpinnerDateModel(new java.util.Date(), null, null, java.util.Calendar.DAY_OF_MONTH));
    spinnerData.setEditor(new JSpinner.DateEditor(spinnerData, "dd/MM/yyyy"));
    spinnerData.setPreferredSize(new Dimension(140, 38));
    Estilo.campos(((JSpinner.DefaultEditor) spinnerData.getEditor()).getTextField());
    spinnerData.addChangeListener(e -> carregarPedidos());

    chkTodosDias = new JCheckBox("Todos os dias");
    chkTodosDias.setOpaque(false);
    chkTodosDias.setForeground(Estilo.CREME);
    chkTodosDias.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    chkTodosDias.addActionListener(e -> {
        spinnerData.setEnabled(!chkTodosDias.isSelected());
        carregarPedidos();
    });

    JButton btnHoje = new JButton("HOJE");
    Estilo.botao(btnHoje);
    btnHoje.addActionListener(e -> {
        chkTodosDias.setSelected(false);
        spinnerData.setEnabled(true);
        spinnerData.setValue(new java.util.Date());
        carregarPedidos();
    });

    lblContagem = new JLabel(" ");
    lblContagem.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblContagem.setForeground(Estilo.DOURADO);

    barra.add(lblFiltro);
    barra.add(spinnerData);
    barra.add(btnHoje);
    barra.add(chkTodosDias);
    barra.add(lblContagem);
    return barra;
}
   @SuppressWarnings("unchecked")
// Solicita os pedidos ao servidor e atualiza a apresentação deles na interface.
private void carregarPedidos() {
    ConexaoController conexao = ConexaoController.getInstance();
    conexao.enviarRequisicao("listarPedidos");
    conexao.enviarRequisicao(OrderUpMain.administradorLogado.getId());
    Object resposta = conexao.receberResposta();

    java.time.LocalDate diaFiltro = ((java.util.Date) spinnerData.getValue())
            .toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
    boolean todosDias = chkTodosDias.isSelected();
    int exibidos = 0;

    painelPedidos.removeAll();

    if (resposta instanceof List) {
        List<Pedido> todosPedidos = (List<Pedido>) resposta;

        for (Pedido p : todosPedidos) {
            String status = p.getStatus();

            boolean visivel;
            if (modoAdmin) {
                visivel = true; // admin vê todos os status
            } else {
                visivel = "PENDENTE".equalsIgnoreCase(status) || "Em preparo".equalsIgnoreCase(status);
            }
            if (!visivel) {
                continue;
            }

            // filtro por dia
            if (!todosDias && (p.getData() == null || !p.getData().equals(diaFiltro))) {
                continue;
            }

            conexao.enviarRequisicao("listarItensPedido");
            conexao.enviarRequisicao(p.getIdPedido());
            Object respostaItens = conexao.receberResposta();

            List<PedidoProduto> itens = (respostaItens instanceof List)
                    ? (List<PedidoProduto>) respostaItens
                    : new ArrayList<>();

            painelPedidos.add(criarCardPedido(p, itens));
            painelPedidos.add(Box.createVerticalStrut(10));
            exibidos++;
        }
    }

    if (exibidos == 0) {
        JLabel vazio = new JLabel("Nenhum pedido para este filtro.");
        vazio.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        vazio.setForeground(Estilo.CREME);
        vazio.setAlignmentX(Component.LEFT_ALIGNMENT);
        painelPedidos.add(vazio);
    }

    lblContagem.setText(exibidos + (exibidos == 1 ? " pedido" : " pedidos"));

    painelPedidos.add(Box.createVerticalGlue());
    painelPedidos.revalidate();
    painelPedidos.repaint();
}

    // Monta o painel visual que apresenta os dados de um pedido e seus itens.
    private JPanel criarCardPedido(Pedido pedido, List<PedidoProduto> itens) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(241, 228, 220));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                        0, 8, 0, 0,
                        Estilo.corStatus(pedido.getStatus())),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)));

        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel cabecalho = new JLabel(String.format("Pedido #%d — Mesa %d — %s",
                pedido.getNumeroPedido(), pedido.getFk_Mesa_NumeroMesa(), pedido.getStatus()));
        cabecalho.setFont(new Font("Segoe UI", Font.BOLD, 18));
        cabecalho.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.add(cabecalho);
        card.add(Box.createVerticalStrut(8));

        if (itens.isEmpty()) {
            JLabel semItens = new JLabel("Nenhum item encontrado.");
            semItens.setAlignmentX(Component.LEFT_ALIGNMENT);
            card.add(semItens);
        } else {
            for (PedidoProduto item : itens) {
                JLabel lblItem = new JLabel(String.format("• %dx %s", item.getQuantidade(), item.getNomeProduto()));
                lblItem.setFont(new Font("Segoe UI", Font.PLAIN, 15));
                lblItem.setAlignmentX(Component.LEFT_ALIGNMENT);
                card.add(lblItem);

                if (item.getObservacao() != null && !item.getObservacao().isBlank()) {
                    JLabel lblObs = new JLabel("     Obs: " + item.getObservacao());
                    lblObs.setFont(new Font("Segoe UI", Font.ITALIC, 13));
                    lblObs.setForeground(new Color(150, 40, 40));
                    lblObs.setAlignmentX(Component.LEFT_ALIGNMENT);
                    card.add(lblObs);
                }
            }
        }

        card.add(Box.createVerticalStrut(10));

        if (!modoAdmin) {
            JButton btnPronto = new JButton("MARCAR COMO PRONTO");
            Estilo.botao(btnPronto, Estilo.VERDE, Color.WHITE);
            btnPronto.setAlignmentX(Component.LEFT_ALIGNMENT);
            btnPronto.addActionListener(e -> marcarComoPronto(pedido));
            card.add(btnPronto);

            card.add(Box.createVerticalStrut(5));
        }

        if (modoAdmin) {

            JButton btnDetalhes = new JButton("VER DETALHES");
            Estilo.botao(btnDetalhes);
            btnDetalhes.setAlignmentX(Component.LEFT_ALIGNMENT);
            btnDetalhes.addActionListener(e -> mostrarDetalhesPedido(pedido, itens));
            card.add(btnDetalhes);
        }
        card.setMaximumSize(new Dimension(
                Integer.MAX_VALUE,
                card.getPreferredSize().height));
        return card;
    }

    // Solicita a alteração do pedido para o estado de pronto.
    private void marcarComoPronto(Pedido pedido) {
        ConexaoController conexao = ConexaoController.getInstance();
        conexao.enviarRequisicao("atualizarStatusPedido");
        conexao.enviarRequisicao(pedido.getIdPedido());
        conexao.enviarRequisicao("PRONTO");
        Object resposta = conexao.receberResposta();

        if (Boolean.TRUE.equals(resposta)) {
            carregarPedidos();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao atualizar status do pedido.");
        }
    }

    // Exibe uma janela ou painel com os detalhes e os itens do pedido selecionado.
    private void mostrarDetalhesPedido(Pedido pedido, List<PedidoProduto> itens) {

        JDialog dialog = new JDialog(this, "Detalhes do Pedido #" + pedido.getNumeroPedido(), true);
        dialog.setLayout(new BorderLayout(10, 10));
        dialog.setSize(450, 400);
        dialog.setLocationRelativeTo(this);

        // Cabeçalho com informações gerais
        JPanel painelCabecalho = new JPanel();
        painelCabecalho.setLayout(new BoxLayout(painelCabecalho, BoxLayout.Y_AXIS));
        painelCabecalho.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblMesa = new JLabel("Mesa: " + pedido.getFk_Mesa_NumeroMesa());
        JLabel lblStatus = new JLabel("Status: " + pedido.getStatus());
        JLabel lblGarcom = new JLabel("Garçom (CPF): " + pedido.getFk_Garcom_Cpf());
        JLabel lblData = new JLabel("Data: " + pedido.getData());

        lblMesa.setFont(new Font("Segoe UI", Font.BOLD, 16));

        painelCabecalho.add(lblMesa);
        painelCabecalho.add(lblStatus);
        painelCabecalho.add(lblGarcom);
        painelCabecalho.add(lblData);

        dialog.add(painelCabecalho, BorderLayout.NORTH);

        // Tabela de itens
        String[] colunas = {"Produto", "Qtd", "Preço Unit.", "Subtotal"};
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            @Override
            // Verifica uma condição do objeto e retorna o resultado lógico.
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        double somaTotal = 0;

        for (PedidoProduto item : itens) {
            double subtotal = item.getQuantidade() * item.getPrecoUnitario();
            somaTotal += subtotal;

            modelo.addRow(new Object[]{
                item.getNomeProduto(),
                item.getQuantidade(),
                String.format("R$ %.2f", item.getPrecoUnitario()),
                String.format("R$ %.2f", subtotal)
            });
        }

        JTable tabelaItens = new JTable(modelo);
        JScrollPane scrollTabela = new JScrollPane(tabelaItens);
        dialog.add(scrollTabela, BorderLayout.CENTER);

        // Rodapé com o total
        JPanel painelRodape = new JPanel();
        painelRodape.setLayout(new BoxLayout(painelRodape, BoxLayout.Y_AXIS));
        painelRodape.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTotalCalculado = new JLabel(String.format("Total (itens): R$ %.2f", somaTotal));
        lblTotalCalculado.setFont(new Font("Segoe UI", Font.BOLD, 15));

        JLabel lblTotalRegistrado = new JLabel(String.format("Valor registrado no pedido: R$ %.2f", pedido.getValorTotal()));

        painelRodape.add(lblTotalCalculado);
        painelRodape.add(lblTotalRegistrado);

        // Observações (se algum item tiver)
        boolean temObservacao = itens.stream().anyMatch(i -> i.getObservacao() != null && !i.getObservacao().isBlank());
        if (temObservacao) {
            JLabel lblObsTitulo = new JLabel("Observações:");
            lblObsTitulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
            painelRodape.add(Box.createVerticalStrut(8));
            painelRodape.add(lblObsTitulo);

            for (PedidoProduto item : itens) {
                if (item.getObservacao() != null && !item.getObservacao().isBlank()) {
                    JLabel lblObs = new JLabel("- " + item.getNomeProduto() + ": " + item.getObservacao());
                    lblObs.setFont(new Font("Segoe UI", Font.ITALIC, 12));
                    painelRodape.add(lblObs);
                }
            }
        }
        JButton btnMarcarPago = new JButton("MARCAR COMO PAGO");
        btnMarcarPago.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnMarcarPago.addActionListener(e -> {
            int confirmacao = JOptionPane.showConfirmDialog(dialog,
                    "Confirmar pagamento do Pedido #" + pedido.getNumeroPedido()
                    + " e liberar a Mesa " + pedido.getFk_Mesa_NumeroMesa() + "?",
                    "Confirmar Pagamento",
                    JOptionPane.YES_NO_OPTION);

            if (confirmacao == JOptionPane.YES_OPTION) {
                boolean sucesso = marcarComoPago(pedido);
                if (sucesso) {
                    JOptionPane.showMessageDialog(dialog, "Pedido pago e mesa liberada!");
                    dialog.dispose();
                    carregarPedidos(); // atualiza a lista
                } else {
                    JOptionPane.showMessageDialog(dialog, "Erro ao processar pagamento.");
                }
            }
        });

        painelRodape.add(Box.createVerticalStrut(10));
        painelRodape.add(btnMarcarPago);

        dialog.add(painelRodape, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }

    // Executa o fluxo de confirmação do pagamento do pedido.
    private boolean marcarComoPago(Pedido pedido) {
        ConexaoController conexao = ConexaoController.getInstance();

        // 1. Atualiza o status do pedido para PAGO
        conexao.enviarRequisicao("atualizarStatusPedido");
        conexao.enviarRequisicao(pedido.getIdPedido());
        conexao.enviarRequisicao("PAGO");
        Object respostaStatus = conexao.receberResposta();

        if (!Boolean.TRUE.equals(respostaStatus)) {
            return false;
        }

        // 2. Libera a mesa (disponibilidade = 1 = LIVRE)
        com.example.orderup.modelDominio.Mesa mesaLiberada
                = new com.example.orderup.modelDominio.Mesa(
                        pedido.getFk_Mesa_NumeroMesa(),
                        1,
                        OrderUpMain.administradorLogado
                );

        conexao.enviarRequisicao("atualizarMesa");
        conexao.enviarRequisicao(mesaLiberada);
        Object respostaMesa = conexao.receberResposta();

        return Boolean.TRUE.equals(respostaMesa);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    // Inicializa e posiciona os componentes visuais da janela. Este trecho é gerado pelo editor GUI do NetBeans.
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        painelPedidos = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(116, 39, 19));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(241, 228, 220));
        jLabel1.setText("PEDIDOS");

        jButton1.setBackground(new java.awt.Color(241, 228, 220));
        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jButton1.setText("VOLTAR");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout painelPedidosLayout = new javax.swing.GroupLayout(painelPedidos);
        painelPedidos.setLayout(painelPedidosLayout);
        painelPedidosLayout.setHorizontalGroup(
            painelPedidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 636, Short.MAX_VALUE)
        );
        painelPedidosLayout.setVerticalGroup(
            painelPedidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 316, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(painelPedidos);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jButton1)
                        .addGap(254, 254, 254)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(81, 81, 81)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 638, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(81, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jButton1)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 318, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(55, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Trata o evento de interação do usuário e executa a ação associada a este componente da interface.
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        this.dispose();
        if (modoAdmin) {
            telaPrincipal tela = new telaPrincipal();
            tela.setVisible(true);
        } else {
            telaCozinha tela = new telaCozinha();
            tela.setVisible(true);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new pedidos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel painelPedidos;
    // End of variables declaration//GEN-END:variables
}

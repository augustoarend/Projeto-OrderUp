package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.text.JTextComponent;

/**
 * Reúne métodos utilitários para padronizar a aparência dos componentes e das telas Swing do sistema.
 */
public class Estilo {

    // ===== Paleta =====
    public static final Color MARROM = new Color(116, 39, 19);
    public static final Color MARROM_ESCURO = new Color(74, 24, 12);
    public static final Color CREME = new Color(241, 228, 220);
    public static final Color DOURADO = new Color(212, 160, 60);
    public static final Color VERDE = new Color(46, 125, 70);
    public static final Color LIVRE = new Color(190, 235, 190);
    public static final Color OCUPADA = new Color(245, 175, 170);

    // ===== Tamanho único das janelas (mude só aqui) =====
    public static final int LARGURA = 1100;
    public static final int ALTURA = 720;
    private static final String CAMINHO_LOGO = "/imagens/logo.png";

    // Chame uma vez, na primeira linha do main do OrderUpMain
    // Aplica ou fornece a configuração visual reutilizável indicada pelo nome do método.
    public static void tema() {
        Font base = new Font("Segoe UI", Font.PLAIN, 14);
        for (Object chave : java.util.Collections.list(UIManager.getDefaults().keys())) {
            if (UIManager.get(chave) instanceof javax.swing.plaf.FontUIResource) {
                UIManager.put(chave, new javax.swing.plaf.FontUIResource(base));
            }
        }
        UIManager.put("OptionPane.background", CREME);
        UIManager.put("OptionPane.messageForeground", MARROM_ESCURO);
        UIManager.put("Panel.background", CREME);
    }

    // ===== Estrutura das telas =====

    // Menus, login e formulários: conteúdo no centro, logo no topo
    public static void centralizar(JFrame frame, JPanel painel) {
        JPanel moldura = new JPanel(new BorderLayout());
        moldura.setBackground(MARROM);
        moldura.setBorder(BorderFactory.createLineBorder(DOURADO, 2));
        moldura.add(painel, BorderLayout.CENTER);

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBackground(MARROM_ESCURO);
        centro.add(moldura);

        JPanel topo = faixa();
        JPanel meio = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        meio.setOpaque(false);
        meio.add(logo(56));
        topo.add(meio, BorderLayout.CENTER);

        JPanel raiz = new JPanel(new BorderLayout());
        raiz.setBackground(MARROM_ESCURO);
        raiz.add(topo, BorderLayout.NORTH);
        raiz.add(centro, BorderLayout.CENTER);
        aplicar(frame, raiz);
    }

    // Telas de lista: topo (logo + título + voltar), botões na lateral, lista ocupando o resto
   // Configura a estrutura visual padrão de uma tela de listagem.
   public static void montarLista(JFrame frame, String texto, JScrollPane lista, JButton voltar, JButton... acoes) {
    construirLista(frame, texto, lista, voltar, null, acoes);
}

// Configura uma tela de listagem que também possui uma barra de filtros.
public static void montarListaComFiltro(JFrame frame, String texto, JScrollPane lista, JButton voltar, JComponent barra) {
    construirLista(frame, texto, lista, voltar, barra, new JButton[0]);
}

// Monta os elementos comuns de layout utilizados nas telas de listagem.
private static void construirLista(JFrame frame, String texto, JScrollPane lista, JButton voltar, JComponent barra, JButton[] acoes) {
        JPanel topo = faixa();
        topo.add(logo(56), BorderLayout.WEST);

        JLabel lblTitulo = new JLabel(texto, SwingConstants.CENTER);
        titulo(lblTitulo);
        topo.add(lblTitulo, BorderLayout.CENTER);

        botao(voltar);
        voltar.setText("VOLTAR");
        voltar.setPreferredSize(new Dimension(120, 42));
        JPanel areaVoltar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 6));
        areaVoltar.setOpaque(false);
        areaVoltar.add(voltar);
        topo.add(areaVoltar, BorderLayout.EAST);

        JPanel raiz = new JPanel(new BorderLayout());
        raiz.setBackground(MARROM_ESCURO);
        raiz.add(topo, BorderLayout.NORTH);

        if (acoes.length > 0) {
            JPanel lateral = new JPanel();
            lateral.setLayout(new BoxLayout(lateral, BoxLayout.Y_AXIS));
            lateral.setBackground(MARROM);
            lateral.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 0, 3, DOURADO),
                    BorderFactory.createEmptyBorder(28, 20, 20, 20)));
            for (JButton b : acoes) {
                botao(b);
                Dimension d = new Dimension(210, 46);
                b.setPreferredSize(d);
                b.setMinimumSize(d);
                b.setMaximumSize(d);
                b.setAlignmentX(Component.CENTER_ALIGNMENT);
                lateral.add(b);
                lateral.add(Box.createVerticalStrut(14));
            }
            lateral.add(Box.createVerticalGlue());
            raiz.add(lateral, BorderLayout.WEST);
        }

        lista.setBorder(BorderFactory.createLineBorder(DOURADO, 2));
        lista.getVerticalScrollBar().setUnitIncrement(16);
        Component view = lista.getViewport().getView();
        if (view != null) {
            lista.getViewport().setBackground(view.getBackground());
        }

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(MARROM_ESCURO);
        centro.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        centro.add(lista, BorderLayout.CENTER);
          if (barra != null) {
            centro.add(barra, BorderLayout.NORTH);
        }
        raiz.add(centro, BorderLayout.CENTER);

        aplicar(frame, raiz);
    }

    // Executa a etapa de processamento indicada pelo nome do método, apoiando o fluxo desta funcionalidade.
    private static JPanel faixa() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(MARROM_ESCURO);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 3, 0, DOURADO),
                BorderFactory.createEmptyBorder(8, 20, 8, 20)));
        return p;
    }

    // Executa a etapa de processamento indicada pelo nome do método, apoiando o fluxo desta funcionalidade.
    private static void aplicar(JFrame frame, JPanel raiz) {
        frame.setContentPane(raiz);
        frame.setMinimumSize(new Dimension(1000, 680));
        frame.setSize(LARGURA, ALTURA);
        frame.setLocationRelativeTo(null);
        java.net.URL url = Estilo.class.getResource(CAMINHO_LOGO);
        if (url != null) {
            frame.setIconImage(new ImageIcon(url).getImage());
        }
    }

    // ===== Logo (se o arquivo não existir, mostra um espaço reservado) =====
    // Aplica ou fornece a configuração visual reutilizável indicada pelo nome do método.
    public static JLabel logo(int altura) {
        JLabel l = new JLabel();
        java.net.URL url = Estilo.class.getResource(CAMINHO_LOGO);
        if (url != null) {
            ImageIcon original = new ImageIcon(url);
            int largura = Math.max(1, original.getIconWidth() * altura / Math.max(1, original.getIconHeight()));
            l.setIcon(new ImageIcon(original.getImage().getScaledInstance(largura, altura, Image.SCALE_SMOOTH)));
        } else {
            l.setText("LOGO");
            l.setHorizontalAlignment(SwingConstants.CENTER);
            l.setFont(new Font("Segoe UI", Font.BOLD, 16));
            l.setForeground(DOURADO);
            l.setPreferredSize(new Dimension(altura * 2, altura));
            l.setBorder(BorderFactory.createDashedBorder(DOURADO, 2, 5, 3, true));
        }
        return l;
    }

    // ===== Componentes =====
    // Aplica ou fornece a configuração visual reutilizável indicada pelo nome do método.
    public static void titulo(JLabel l) {
        titulo(l, 32);
    }

    // Aplica ou fornece a configuração visual reutilizável indicada pelo nome do método.
    public static void titulo(JLabel l, int tamanho) {
        l.setFont(new Font("Segoe UI", Font.BOLD, tamanho));
        l.setForeground(CREME);
    }

    // Aplica ou fornece a configuração visual reutilizável indicada pelo nome do método.
    public static void rotulos(JLabel... ls) {
        for (JLabel l : ls) {
            l.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            l.setForeground(CREME);
        }
    }

    // Aplica ou fornece a configuração visual reutilizável indicada pelo nome do método.
    public static void link(JLabel l) {
        l.setFont(new Font("Segoe UI", Font.BOLD, 14));
        l.setForeground(DOURADO);
        l.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    // Aplica ou fornece a configuração visual reutilizável indicada pelo nome do método.
    public static void campos(JTextComponent... cs) {
        for (JTextComponent c : cs) {
            c.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            c.setForeground(MARROM_ESCURO);
            c.setCaretColor(MARROM_ESCURO);
            if (c instanceof JTextArea) {
                JTextArea a = (JTextArea) c;
                a.setLineWrap(true);
                a.setWrapStyleWord(true);
                a.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
            } else {
                c.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(DOURADO, 1),
                        BorderFactory.createEmptyBorder(3, 8, 3, 8)));
            }
        }
    }

    // Aplica ou fornece a configuração visual reutilizável indicada pelo nome do método.
    public static void botao(JButton b) {
        botao(b, CREME, MARROM_ESCURO);
    }

    // Aplica ou fornece a configuração visual reutilizável indicada pelo nome do método.
    public static void botao(JButton b, Color fundo, Color texto) {
        Color hover = misturar(fundo, Color.WHITE, 0.35f);
        b.setBackground(fundo);
        b.setForeground(texto);
        b.setFont(new Font("Segoe UI", Font.BOLD, 15));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DOURADO, 1),
                BorderFactory.createEmptyBorder(8, 14, 8, 14)));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            // Trata o evento do mouse sobre o componente.
            public void mouseEntered(java.awt.event.MouseEvent e) {
                b.setBackground(hover);
            }

            @Override
            // Trata o evento do mouse sobre o componente.
            public void mouseExited(java.awt.event.MouseEvent e) {
                b.setBackground(fundo);
            }
        });
    }

    // Aplica ou fornece a configuração visual reutilizável indicada pelo nome do método.
    public static void tabela(JTable t) {
        t.setRowHeight(34);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        t.setShowGrid(false);
        t.setIntercellSpacing(new Dimension(0, 0));
        t.setFillsViewportHeight(true);
        t.setBackground(CREME);
        t.setSelectionBackground(DOURADO);
        t.setSelectionForeground(MARROM_ESCURO);

        DefaultTableCellRenderer celula = new DefaultTableCellRenderer() {
            @Override
            // Atualiza o atributo correspondente deste objeto com o valor recebido.
            protected void setValue(Object value) {
                if (value instanceof Icon) {
                    setIcon((Icon) value);
                    setText("");
                    setHorizontalAlignment(SwingConstants.CENTER);
                } else {
                    setIcon(null);
                    setHorizontalAlignment(SwingConstants.LEADING);
                    super.setValue(value);
                }
            }

            @Override
            // Retorna o valor do atributo correspondente deste objeto.
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel, boolean foco, int linha, int col) {
                super.getTableCellRendererComponent(tb, v, sel, false, linha, col);
                if (sel) {
                    setBackground(DOURADO);
                } else {
                    setBackground(linha % 2 == 0 ? CREME : Color.WHITE);
                }
                setForeground(MARROM_ESCURO);
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return this;
            }
        };
        t.setDefaultRenderer(Object.class, celula);
        t.setDefaultRenderer(Icon.class, celula);
        t.setDefaultRenderer(ImageIcon.class, celula);

        t.getTableHeader().setReorderingAllowed(false);
        t.getTableHeader().setPreferredSize(new Dimension(t.getTableHeader().getPreferredSize().width, 40));
        t.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            // Retorna o valor do atributo correspondente deste objeto.
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel, boolean foco, int linha, int col) {
                super.getTableCellRendererComponent(tb, v, false, false, linha, col);
                setBackground(MARROM_ESCURO);
                setForeground(CREME);
                setFont(new Font("Segoe UI", Font.BOLD, 15));
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                setHorizontalAlignment(SwingConstants.LEADING);
                return this;
            }
        });
    }

    // Retorna a cor associada ao status recebido para padronizar sua identificação visual.
    public static Color corStatus(String status) {
        if (status == null) {
            return Color.GRAY;
        }
        switch (status.toUpperCase()) {
            case "PENDENTE":   return new Color(230, 180, 40);
            case "EM PREPARO": return new Color(230, 120, 30);
            case "PRONTO":     return new Color(60, 160, 80);
            case "PAGO":       return new Color(120, 120, 120);
            default:           return Color.GRAY;
        }
    }

    // Executa a etapa de processamento indicada pelo nome do método, apoiando o fluxo desta funcionalidade.
    private static Color misturar(Color a, Color b, float t) {
        return new Color(
                Math.round(a.getRed() + (b.getRed() - a.getRed()) * t),
                Math.round(a.getGreen() + (b.getGreen() - a.getGreen()) * t),
                Math.round(a.getBlue() + (b.getBlue() - a.getBlue()) * t));
    }
}
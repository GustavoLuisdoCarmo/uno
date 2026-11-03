import javax.swing.*;
import java.awt.*;

public class Tela {
    private Jogo jogo;
    private JFrame janela;
    private JPanel painelCentro;
    private JPanel painelMao;
    private JButton botaoBaralho;
    private JLabel textoPilhaJogo;

    public Tela() {
        // faz as cores dos botões aparecerem no Windows
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // se falhar, segue com o visual padrão
        }

        jogo = new Jogo();

        janela = new JFrame("Uno");
        janela.setSize(1000, 500);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(new BorderLayout());

        painelCentro = new JPanel();
        painelMao = new JPanel(new GridLayout(0, 8, 5, 5));

        // clicar no baralho compra uma carta
        botaoBaralho = new JButton();
        botaoBaralho.setPreferredSize(new Dimension(140, 200));
        botaoBaralho.addActionListener(e -> {
            jogo.comprar();
            atualizarTela();
        });

        textoPilhaJogo = new JLabel("", SwingConstants.CENTER);
        textoPilhaJogo.setOpaque(true);
        textoPilhaJogo.setPreferredSize(new Dimension(140, 200));
        textoPilhaJogo.setFont(new Font("Arial", Font.BOLD, 18));

        painelCentro.add(botaoBaralho);
        painelCentro.add(textoPilhaJogo);

        janela.add(painelCentro, BorderLayout.CENTER);
        janela.add(painelMao, BorderLayout.SOUTH);

        atualizarTela();
        janela.setVisible(true);
    }

    public void atualizarTela() {
        botaoBaralho.setText("<html><center>Baralho<br>"
                + jogo.getQuantidadeBaralho() + " cartas</center></html>");

        Carta topo = jogo.getTopoJogo();
        if (topo != null) {
            textoPilhaJogo.setText("<html><center>" + topo.getCor()
                    + "<br>" + topo.getValor() + "</center></html>");
            textoPilhaJogo.setBackground(corDaCarta(topo.getCor()));
            textoPilhaJogo.setForeground(corDoTexto(topo.getCor()));
        }

        // reconstrói a mão do zero a cada atualização
        painelMao.removeAll();
        for (int i = 0; i < jogo.getQuantidadeMao(); i++) {
            adicionarBotaoCarta(i);
        }
        painelMao.revalidate();
        painelMao.repaint();
    }

    public void adicionarBotaoCarta(int indice) {
        Carta carta = jogo.getCartaMao(indice);

        JButton botao = new JButton(carta.getValor());
        botao.setBackground(corDaCarta(carta.getCor()));
        botao.setForeground(corDoTexto(carta.getCor()));
        botao.setOpaque(true);
        botao.setPreferredSize(new Dimension(110, 80));

        botao.addActionListener(e -> {
            int antes = jogo.getQuantidadeMao();
            jogo.jogar(indice);

            // se a mão não diminuiu, a jogada foi inválida
            if (jogo.getQuantidadeMao() == antes) {
                JOptionPane.showMessageDialog(janela, "Jogada inválida!");
            }
            atualizarTela();
        });

        painelMao.add(botao);
    }

    private Color corDaCarta(String cor) {
        if (cor.equals("Vermelho")) return new Color(200, 30, 30);
        if (cor.equals("Amarelo"))  return new Color(240, 200, 0);
        if (cor.equals("Verde"))    return new Color(30, 150, 60);
        if (cor.equals("Azul"))     return new Color(30, 80, 200);
        return Color.DARK_GRAY;     // "Sem cor"
    }

    private Color corDoTexto(String cor) {
        if (cor.equals("Amarelo")) return Color.BLACK;
        return Color.WHITE;
    }
}
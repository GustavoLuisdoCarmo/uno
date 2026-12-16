import javax.swing.*;
import java.awt.*;

/*
 * Tela: a interface gráfica (Swing). Mostra o estado do Jogo e repassa os cliques.
 * Não decide nenhuma regra.
 */
public class Tela {
    // jogo guarda as regras; os outros atributos são componentes da janela.
    private Jogo jogo;
    private JFrame janela;
    private JPanel painelCentro;
    private JPanel painelMao;
    private JButton botaoBaralho;
    private JLabel textoPilhaJogo;
    private JPanel painelNorte;
    private JPanel painelLeste;
    private JPanel painelOeste;
    private JLabel[] textosNPC;
    private JLabel textoEstado;
    private JLabel textoMensagem;
    private JPanel painelCores;
    private JButton[] botoesCores;

    // Monta a janela uma única vez. Depois só atualizarTela() muda o conteúdo.
    public Tela() {
        // faz as cores dos botões aparecerem no Windows
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // se falhar, segue com o visual padrão
        }

        jogo = new Jogo();

        janela = new JFrame("Uno");
        janela.setSize(1100, 750);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(new BorderLayout());

        // baralho (clicar compra uma carta) e topo da pilha
        botaoBaralho = new JButton();
        botaoBaralho.setPreferredSize(new Dimension(140, 200));
        // lambda: código executado quando o botão é clicado
        botaoBaralho.addActionListener(e -> {
            jogo.comprar();
            jogo.executarNPCs();
            atualizarTela();
        });

        textoPilhaJogo = new JLabel("", SwingConstants.CENTER);
        textoPilhaJogo.setOpaque(true);
        textoPilhaJogo.setPreferredSize(new Dimension(140, 200));
        textoPilhaJogo.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel painelCartas = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        painelCartas.add(botaoBaralho);
        painelCartas.add(textoPilhaJogo);

        // estado da partida e mensagens
        textoEstado = new JLabel("", SwingConstants.CENTER);
        textoEstado.setFont(new Font("Arial", Font.BOLD, 16));
        textoMensagem = new JLabel("", SwingConstants.CENTER);
        textoMensagem.setFont(new Font("Arial", Font.PLAIN, 14));

        // quatro botões de escolha de cor (coringa do humano)
        String[] nomesCores = {"Vermelho", "Amarelo", "Verde", "Azul"};
        painelCores = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        botoesCores = new JButton[4];
        for (int i = 0; i < 4; i++) {
            // cada botão guarda a sua própria cor para usar no clique
            String cor = nomesCores[i];
            JButton botao = new JButton(cor);
            botao.setBackground(corDaCarta(cor));
            botao.setForeground(corDoTexto(cor));
            botao.setOpaque(true);
            botao.addActionListener(e -> {
                jogo.escolherCor(cor);
                jogo.executarNPCs();
                atualizarTela();
            });
            botoesCores[i] = botao;
            painelCores.add(botao);
        }

        // área do meio: estado, mensagem e botões de cor, um embaixo do outro
        JPanel painelInfo = new JPanel(new GridLayout(3, 1));
        painelInfo.setPreferredSize(new Dimension(900, 150));
        painelInfo.add(textoEstado);
        painelInfo.add(textoMensagem);
        painelInfo.add(painelCores);

        painelCentro = new JPanel(new BorderLayout());
        painelCentro.add(painelCartas, BorderLayout.CENTER);
        painelCentro.add(painelInfo, BorderLayout.SOUTH);

        // NPCs: o vetor guarda NPC 1, NPC 2 e NPC 3 nas posições 0, 1 e 2
        textosNPC = new JLabel[3];
        for (int i = 0; i < 3; i++) {
            textosNPC[i] = new JLabel("", SwingConstants.CENTER);
            textosNPC[i].setOpaque(true);
            textosNPC[i].setPreferredSize(new Dimension(130, 70));
        }
        painelLeste = new JPanel();   // NPC 1
        painelLeste.add(textosNPC[0]);
        painelNorte = new JPanel();   // NPC 2
        painelNorte.add(textosNPC[1]);
        painelOeste = new JPanel();   // NPC 3
        painelOeste.add(textosNPC[2]);

        // 8 cartas por linha; 0 significa quantas linhas forem necessárias
        // mão do humano
        painelMao = new JPanel(new GridLayout(0, 8, 5, 5));

        // BorderLayout: jogador embaixo, NPC 1 à direita, NPC 2 em cima e
        // NPC 3 à esquerda, formando a mesa
        janela.add(painelCentro, BorderLayout.CENTER);
        janela.add(painelMao, BorderLayout.SOUTH);
        janela.add(painelNorte, BorderLayout.NORTH);
        janela.add(painelLeste, BorderLayout.EAST);
        janela.add(painelOeste, BorderLayout.WEST);

        atualizarTela();
        janela.setVisible(true);
    }

    // O humano só age na sua vez, sem escolha de cor pendente e com a partida em andamento
    private boolean humanoPodeAgir() {
        return !jogo.isEncerrado()
                && !jogo.isAguardandoCor()
                && jogo.getJogadorAtual() == 0;
    }

    // Lê o estado do Jogo e redesenha tudo. É chamada depois de cada clique.
    public void atualizarTela() {
        boolean vezHumana = humanoPodeAgir();
        String corAtual = jogo.getCorAtual();

        // baralho
        botaoBaralho.setText("<html><center>Baralho<br>"
                + jogo.getQuantidadeBaralho() + " cartas</center></html>");
        botaoBaralho.setEnabled(vezHumana);

        // topo da pilha: valor da carta e a cor que está valendo
        Carta topo = jogo.getTopoJogo();
        if (topo != null) {
            textoPilhaJogo.setText("<html><center>" + topo.getValor()
                    + "<br>" + corAtual + "</center></html>");
            textoPilhaJogo.setBackground(corDaCarta(corAtual));
            textoPilhaJogo.setForeground(corDoTexto(corAtual));
        }

        // NPCs: nome e quantidade de cartas, sem mostrar as cartas
        for (int i = 0; i < 3; i++) {
            Jogador npc = jogo.getJogador(i + 1);
            textosNPC[i].setText("<html><center>" + npc.getNome() + "<br>"
                    + npc.getQuantidadeMao() + " cartas</center></html>");
            // destaca em amarelo o NPC da vez
            boolean naVez = !jogo.isEncerrado() && jogo.getJogadorAtual() == i + 1;
            textosNPC[i].setBackground(naVez ? new Color(255, 235, 130) : new Color(225, 225, 225));
        }

        // vez, sentido e cor atual
        String sentido = jogo.getSentido() == 1 ? "anti-horário" : "horário";
        if (jogo.isEncerrado()) {
            textoEstado.setText("Partida encerrada");
        } else {
            textoEstado.setText("Vez: " + jogo.getJogador(jogo.getJogadorAtual()).getNome()
                    + "   |   Sentido: " + sentido
                    + "   |   Cor atual: " + corAtual);
        }

        // mensagem (com quebra de linha automática)
        textoMensagem.setText("<html><div style='width:800px; text-align:center'>"
                + jogo.getMensagem() + "</div></html>");

        // botões de cor: só ativos quando o humano precisa escolher
        for (int i = 0; i < 4; i++) {
            botoesCores[i].setEnabled(jogo.isAguardandoCor() && !jogo.isEncerrado());
        }

        // reconstrói a mão do humano a cada atualização
        painelMao.removeAll();
        for (int i = 0; i < jogo.getQuantidadeMao(); i++) {
            adicionarBotaoCarta(i);
        }
        painelMao.revalidate();
        painelMao.repaint();
    }

    // Cria o botão de uma carta da mão. O índice fica guardado no lambda e
    // é ele que vai para jogo.jogar().
    public void adicionarBotaoCarta(int indice) {
        Carta carta = jogo.getCartaMao(indice);

        JButton botao = new JButton(carta.getValor());
        botao.setBackground(corDaCarta(carta.getCor()));
        botao.setForeground(corDoTexto(carta.getCor()));
        botao.setOpaque(true);
        botao.setPreferredSize(new Dimension(110, 80));
        botao.setEnabled(humanoPodeAgir());

        botao.addActionListener(e -> {
            jogo.jogar(indice);
            jogo.executarNPCs();
            atualizarTela();
        });

        painelMao.add(botao);
    }

    // Converte o nome da cor em cor do Swing.
    private Color corDaCarta(String cor) {
        if (cor.equals("Vermelho")) return new Color(200, 30, 30);
        if (cor.equals("Amarelo"))  return new Color(240, 200, 0);
        if (cor.equals("Verde"))    return new Color(30, 150, 60);
        if (cor.equals("Azul"))     return new Color(30, 80, 200);
        return Color.DARK_GRAY;     // "Sem cor"
    }

    // Texto preto no amarelo e branco nas outras, para dar contraste.
    private Color corDoTexto(String cor) {
        if (cor.equals("Amarelo")) return Color.BLACK;
        return Color.WHITE;
    }
}
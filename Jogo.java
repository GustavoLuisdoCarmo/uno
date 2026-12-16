/*
 * Jogo: as regras e o estado da partida. Não desenha nada; quem desenha é a Tela.
 *
 * Caminho de uma jogada:
 * jogar -> realizarJogada -> aplicarEfeito da carta -> finalizarJogada -> passarVez.
 * Depois a Tela chama executarNPCs e redesenha.
 */
public class Jogo {
    // baralho: monte de compra. pilhaJogo: cartas já jogadas.
    private Baralho baralho;
    private Pilha pilhaJogo;
    private Jogador[] jogadores;
    // jogadorAtual: índice de 0 a 3.
    private int jogadorAtual;
    // sentido: +1 ou -1 (Inverter troca o sinal).
    private int sentido;
    // corAtual: cor que está valendo (pode ser a escolhida num coringa).
    private String corAtual;
    // passos: 1 normalmente, 2 quando o próximo foi bloqueado.
    private int passos;
    // aguardandoCor: o jogo está parado esperando o humano escolher a cor.
    private boolean aguardandoCor;
    // encerrado: alguém já venceu.
    private boolean encerrado;
    // mensagem: texto que a Tela mostra.
    private String mensagem;

    // Prepara a partida: embaralha, dá 7 cartas a cada um e vira a primeira.
    public Jogo() {
        baralho = new Baralho();
        pilhaJogo = new Pilha();
        baralho.embaralhar();

        // quatro jogadores: o humano é o 0, os NPCs são 1, 2 e 3
        jogadores = new Jogador[4];
        jogadores[0] = new Jogador("Você", false);
        jogadores[1] = new Jogador("NPC 1", true);
        jogadores[2] = new Jogador("NPC 2", true);
        jogadores[3] = new Jogador("NPC 3", true);

        for (int j = 0; j < jogadores.length; j++) {
            for (int i = 0; i < 7; i++) {
                jogadores[j].adicionarCarta(baralho.comprar());
            }
        }

        // carta inicial: precisa ser numérica
        // as especiais retiradas pelo caminho ficam separadas e voltam ao baralho
        Carta[] separadas = new Carta[108];
        int quantidadeSeparadas = 0;

        Carta inicial = baralho.comprar();
        while (inicial != null && !ehNumerica(inicial)) {
            separadas[quantidadeSeparadas] = inicial;
            quantidadeSeparadas++;
            inicial = baralho.comprar();
        }
        pilhaJogo.empilhar(inicial);

        for (int i = 0; i < quantidadeSeparadas; i++) {
            baralho.receberCarta(separadas[i]);
        }
        baralho.embaralhar();

        jogadorAtual = 0;
        sentido = 1;
        passos = 1;
        corAtual = inicial.getCor();
        aguardandoCor = false;
        encerrado = false;
        mensagem = "Sua vez!";
    }

    // Carta numérica: o valor começa com um dígito ("7"), diferente de "+2", "Bloqueio", etc.
    private boolean ehNumerica(Carta carta) {
        return Character.isDigit(carta.getValor().charAt(0));
    }

    // ===== getters =====

    // A Tela lê o estado por estes métodos, sem alterar os atributos.
    public Jogador getJogador(int indice) {
        return jogadores[indice];
    }

    public int getJogadorAtual() {
        return jogadorAtual;
    }

    public int getSentido() {
        return sentido;
    }

    public String getCorAtual() {
        return corAtual;
    }

    public String getMensagem() {
        return mensagem;
    }

    public boolean isEncerrado() {
        return encerrado;
    }

    public boolean isAguardandoCor() {
        return aguardandoCor;
    }

    public Carta getTopoJogo() {
        return pilhaJogo.verTopo();
    }

    public int getQuantidadeBaralho() {
        return baralho.getQuantidade();
    }

    // Mão do jogador humano (índice 0)
    public Carta getCartaMao(int indice) {
        return jogadores[0].getCarta(indice);
    }

    public int getQuantidadeMao() {
        return jogadores[0].getQuantidadeMao();
    }

    // ===== validação =====

    // Só consulta: não altera cartas, mão nem vez. Vale para humano e NPC.
    public boolean podeJogar(Jogador jogador, Carta carta) {
        Carta topo = pilhaJogo.verTopo();
        if (topo == null || carta == null) {
            return false;
        }

        // Coringa comum: vale sobre qualquer carta
        if (carta.getValor().equals("Coringa")) {
            return true;
        }

        // Coringa +4: só vale se a mão não tiver nenhuma carta da cor atual
        if (carta.getValor().equals("Coringa +4")) {
            for (int i = 0; i < jogador.getQuantidadeMao(); i++) {
                if (jogador.getCarta(i).getCor().equals(corAtual)) {
                    return false;
                }
            }
            return true;
        }

        // Carta colorida: mesma cor atual OU mesmo número/símbolo do topo
        return carta.getCor().equals(corAtual)
                || carta.getValor().equals(topo.getValor());
    }

    // ===== vez e sentido =====

    // Índice do próximo jogador no sentido atual, sem alterar jogadorAtual
    public int proximoJogador() {
        // somar o tamanho evita índice negativo quando o sentido é -1;
        // o % faz a roda voltar ao começo
        return (jogadorAtual + sentido + jogadores.length) % jogadores.length;
    }

    // Avança a vez conforme o sentido e os passos, e volta passos para 1
    public void passarVez() {
        // o resto em Java pode ser negativo, por isso: %, soma 4 e % de novo
        jogadorAtual = ((jogadorAtual + sentido * passos) % jogadores.length
                + jogadores.length) % jogadores.length;
        passos = 1;
    }

    // ===== métodos que as cartas especiais chamam =====

    public void inverterSentido() {
        sentido = -sentido;
    }

    // O próximo perde a vez: na próxima passada, salta dois jogadores
    public void pularProximo() {
        passos = 2;
    }

    // Quem joga continua sendo o jogadorAtual; só o próximo recebe as cartas
    public void comprarParaProximo(int quantidade) {
        comprarCartas(proximoJogador(), quantidade);
    }

    // ===== compra e reposição =====

    // Entrega cartas ao jogador indicado, sem mudar a vez.
    // Repõe o baralho quando ele esvazia; se mesmo assim faltar, entrega só as disponíveis.
    public void comprarCartas(int indiceJogador, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            if (baralho.getQuantidade() == 0) {
                reporBaralho();
            }
            Carta carta = baralho.comprar();
            if (carta == null) {
                return;
            }
            jogadores[indiceJogador].adicionarCarta(carta);
        }
    }

    // Separa o topo, passa o resto da pilha para o baralho, devolve o topo e embaralha.
    // corAtual não é alterada.
    public void reporBaralho() {
        Carta topo = pilhaJogo.desempilhar();
        if (topo == null) {
            return;
        }
        while (pilhaJogo.getQuantidade() > 0) {
            baralho.receberCarta(pilhaJogo.desempilhar());
        }
        pilhaJogo.empilhar(topo);
        baralho.embaralhar();
    }

    // ===== ações do humano (chamadas pela Tela) =====

    // Clique no monte. Ignorado se o jogo acabou ou falta escolher a cor.
    public void comprar() {
        if (encerrado || aguardandoCor) {
            return;
        }
        if (jogadores[jogadorAtual].isNpc()) {
            mensagem = "Aguarde a sua vez.";
            return;
        }
        comprarDaVez();
    }

    // Clique numa carta da mão. indice é a posição dela na mão.
    public void jogar(int indice) {
        if (encerrado || aguardandoCor) {
            return;
        }
        if (jogadores[jogadorAtual].isNpc()) {
            mensagem = "Aguarde a sua vez.";
            return;
        }
        realizarJogada(indice);
    }

    // ===== lógica compartilhada por humano e NPC =====

    // Compra uma carta para quem está na vez e encerra a vez dele
    private void comprarDaVez() {
        Jogador jogador = jogadores[jogadorAtual];

        if (baralho.getQuantidade() == 0) {
            reporBaralho();
        }
        Carta carta = baralho.comprar();

        if (carta == null) {
            mensagem = "Não há cartas para comprar. " + jogador.getNome() + " passou a vez.";
        } else {
            jogador.adicionarCarta(carta);
            mensagem = jogador.getNome() + " comprou uma carta.";
        }
        passarVez();
    }

    // Valida antes de remover; se válida, joga, aplica o efeito e finaliza
    private void realizarJogada(int indice) {
        Jogador jogador = jogadores[jogadorAtual];
        Carta carta = jogador.getCarta(indice);

        if (carta == null) {
            return;
        }
        if (!podeJogar(jogador, carta)) {
            mensagem = "Jogada inválida!!!!!!!!!!!! Escolha outra carta ou compre do baralho.";
            return;
        }

        jogador.removerCarta(indice);
        pilhaJogo.empilhar(carta);

        // só cartas coloridas mudam a cor atual; o coringa deixa a escolha para o efeito
        if (!carta.getCor().equals("Sem cor")) {
            corAtual = carta.getCor();
        }

        mensagem = jogador.getNome() + " jogou " + carta.mostrar() + ".";
        passos = 1;
        carta.aplicarEfeito(this);   // polimorfismo: cada carta executa o seu efeito
        finalizarJogada();
    }

    // ===== cor do coringa =====

    // NPC: escolhe na hora. Humano: fica aguardando o clique.
    public void solicitarCor() {
        Jogador jogador = jogadores[jogadorAtual];
        if (jogador.isNpc()) {
            corAtual = jogador.escolherCor();
            mensagem = mensagem + " " + jogador.getNome() + " escolheu a cor " + corAtual + ".";
        } else {
            aguardandoCor = true;
            mensagem = mensagem + " Escolha uma cor.";
        }
    }

    // Escolha do humano: só vale se estiver pendente e for uma das quatro cores
    public void escolherCor(String cor) {
        if (!aguardandoCor) {
            return;
        }
        if (!cor.equals("Vermelho") && !cor.equals("Amarelo")
                && !cor.equals("Verde") && !cor.equals("Azul")) {
            return;
        }
        corAtual = cor;
        aguardandoCor = false;
        mensagem = "Você escolheu a cor " + corAtual + ".";
        finalizarJogada();
    }

    // ===== fim da jogada e vitória =====

    // Se a escolha de cor ainda está pendente, volta ao controle da tela.
    // Senão, verifica a vitória e passa a vez se a partida continuar.
    public void finalizarJogada() {
        if (aguardandoCor) {
            return;
        }
        verificarVitoria();
        if (!encerrado) {
            passarVez();
        }
    }

    // Roda depois do efeito: se o jogador atual ficou sem cartas, ele vence
    public void verificarVitoria() {
        Jogador jogador = jogadores[jogadorAtual];
        if (jogador.getQuantidadeMao() == 0) {
            encerrado = true;
            mensagem = mensagem + " " + jogador.getNome() + " venceu a partida!";
        }
    }

    // ===== NPCs =====

    // Joga a primeira carta válida; se não houver, compra uma e encerra a vez
    public void executarTurnoNPC() {
        Jogador npc = jogadores[jogadorAtual];
        int indice = npc.primeiraCartaValida(this);

        if (indice >= 0) {
            realizarJogada(indice);
        } else {
            comprarDaVez();
        }
    }

    // Executa os NPCs em sequência até chegar ao humano ou a partida terminar
    public void executarNPCs() {
        String historico = mensagem + " ";
        boolean algumNpcJogou = false;

        while (!encerrado && !aguardandoCor && jogadores[jogadorAtual].isNpc()) {
            executarTurnoNPC();
            historico = historico + mensagem + " ";
            algumNpcJogou = true;
        }

        if (algumNpcJogou) {
            mensagem = historico.trim();
            if (!encerrado) {
                mensagem = mensagem + " Sua vez!";
            }
        }
    }
}

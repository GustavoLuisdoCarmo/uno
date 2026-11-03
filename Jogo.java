public class Jogo {
    private Baralho baralho;
    private Pilha pilhaJogo;
    private Carta[] mao;
    private int quantidadeMao;

    public Jogo(){
        this.baralho = new Baralho();
        this.pilhaJogo = new Pilha();
        this.mao = new Carta[108];
        this.quantidadeMao = 0;

        this.baralho.embaralhar();

        for(int i = 0; i < 7; i++){
            Carta cartaComprada = this.baralho.comprar();
            if(cartaComprada != null){
                this.mao[this.quantidadeMao] = cartaComprada;
                this.quantidadeMao++;
            }
        }

        Carta cartaInicial = this.baralho.comprar();
        if(cartaInicial != null){
            this.pilhaJogo.empilhar(cartaInicial);
        }
    }

    public void comprar(){
        if(this.baralho.getQuantidade() > 0 && this.quantidadeMao < this.mao.length){
            Carta novaCarta = this.baralho.comprar();
            if(novaCarta != null){
                this.mao[this.quantidadeMao] = novaCarta;
                this.quantidadeMao++;
            }
        }
    }


    public void jogar(int indice){
        Carta cartaJogada = getCartaMao(indice);
        Carta cartaTopo = getTopoJogo();

        if(cartaJogada == null || cartaTopo == null){
            return;
        }

        String corJogada = cartaJogada.getCor();
        String valorJogada = cartaJogada.getValor();
        String corTopo = cartaTopo.getCor();
        String valorTopo = cartaTopo.getValor();   // corrigido: era getCor()

        boolean jogadaValida = false;

        if(valorJogada.equals("Coringa")){
            // Coringa comum: vale sobre qualquer carta
            jogadaValida = true;
        }
        else if(valorJogada.equals("Coringa +4")){
            // Coringa +4: só vale se a mão não tiver nenhuma carta da cor do topo
            boolean temCorDoTopo = false;
            for(int i = 0; i < this.quantidadeMao; i++){
                if(i != indice && this.mao[i].getCor().equals(corTopo)){
                    temCorDoTopo = true;
                }
            }
            jogadaValida = !temCorDoTopo;
        }
        else if(corJogada.equals(corTopo) || valorJogada.equals(valorTopo)){
            // mesma cor ou mesmo número/símbolo
            jogadaValida = true;
        }

        if(jogadaValida){
            this.pilhaJogo.empilhar(cartaJogada);

            for(int i = indice; i < this.quantidadeMao - 1; i++){
                this.mao[i] = this.mao[i + 1];
            }
            this.mao[this.quantidadeMao - 1] = null;
            this.quantidadeMao--;
        }
        else{
            System.out.println("Jogada Inválida");
        }
    }

    public int getQuantidadeMao() {
        return this.quantidadeMao;
    }

    public Carta getCartaMao(int indice) {
        if (indice >= 0 && indice < this.quantidadeMao){
            return this.mao[indice];
        }
        return null;
    }

    public Carta getTopoJogo() {
        return this.pilhaJogo.verTopo();
    }

    public int getQuantidadeBaralho() {
        return this.baralho.getQuantidade();
    }

}

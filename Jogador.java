import java.util.Random;

public class Jogador {
    private String nome;
    private boolean npc;
    private Carta[] mao;
    private int quantidadeMao;

    public Jogador (String nome, boolean npc) {
        this.nome = nome;
        this.npc = npc;
        this.mao = new Carta[108];
        this.quantidadeMao = 0;
    }

    public void adicionarCarta(Carta carta) {
        if (quantidadeMao < mao.length) {
            mao[quantidadeMao] = carta;
            quantidadeMao++;
        }
    }


    public Carta removerCarta(int indice){
        if(indice < 0 || indice >= quantidadeMao) {
            return null;
        }
        Carta removida = mao[indice];

        for(int i = indice; i < quantidadeMao - 1; i++) {
            mao[i] = mao[i + 1];
        }
        mao[quantidadeMao - 1] = null;
        quantidadeMao--;

        return removida;
    }


    public Carta getCarta(int indice){
        if(indice >= 0 && indice < quantidadeMao){
            return mao[indice];
        }
        return null;
    }

    public int getQuantidadeMao(){
        return quantidadeMao;
    }

    public String getNome(){
        return nome;
    }

    public boolean isNpc(){
        return npc;
    }

    public int primeiraCartaValida(Jogo jogo){
        for(int i = 0; i < quantidadeMao; i++){
            if(jogo.podeJogar(this, mao[i])){
                return i;
            }
        }
        return -1;
    }


    public String escolherCor(){
        for(int i = 0; i < quantidadeMao; i++){
            if(!mao[i].getCor().equals("Sem cor")){
                return mao[i].getCor();
            }
        }
        String[] cores = {"Vermelho" , "Amarelo" , "Verde" , "Azul"};
        Random sorteio = new Random();
        return cores[sorteio.nextInt(cores.length)];
    }
}

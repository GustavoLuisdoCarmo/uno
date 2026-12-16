import java.util.Random;

/*
 * Jogador: guarda o nome e a mão. Serve para o humano e para os NPCs.
 */
public class Jogador {
    // npc indica se o jogador é controlado pelo computador.
    // mao é um vetor de tamanho fixo; quantidadeMao diz quanto está em uso.
    private String nome;
    private boolean npc;
    private Carta[] mao;
    private int quantidadeMao;

    // Começa com a mão vazia; as cartas são dadas pelo Jogo.
    public Jogador (String nome, boolean npc) {
        this.nome = nome;
        this.npc = npc;
        this.mao = new Carta[108];
        this.quantidadeMao = 0;
    }

    // Coloca a carta no fim da mão.
    public void adicionarCarta(Carta carta) {
        if (quantidadeMao < mao.length) {
            mao[quantidadeMao] = carta;
            quantidadeMao++;
        }
    }


    // Remove a carta do índice e puxa as seguintes uma posição para trás,
    // para não ficar buraco no vetor. Índice inválido devolve null.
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


    // Consulta uma carta sem removê-la.
    public Carta getCarta(int indice){
        if(indice >= 0 && indice < quantidadeMao){
            return mao[indice];
        }
        return null;
    }

    // Getters do jogador.
    public int getQuantidadeMao(){
        return quantidadeMao;
    }

    public String getNome(){
        return nome;
    }

    public boolean isNpc(){
        return npc;
    }

    // Estratégia do NPC: joga a primeira carta permitida.
    // Devolve o índice dela, ou -1 se nenhuma servir.
    public int primeiraCartaValida(Jogo jogo){
        for(int i = 0; i < quantidadeMao; i++){
            if(jogo.podeJogar(this, mao[i])){
                return i;
            }
        }
        return -1;
    }


    // Cor escolhida pelo NPC no coringa: a da primeira carta colorida
    // da mão. Se só sobraram coringas (ou nada), sorteia.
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

/*
 * Pilha: a pilha de descarte, onde vão as cartas jogadas.
 * Estrutura LIFO (a última que entra é a primeira que sai) feita com vetor.
 */
public class Pilha {
    // Vetor de tamanho fixo; quantidade diz quantas posições estão em uso.
    private Carta[] cartas;
    private int quantidade;

    // 108 é o total de cartas do baralho, então a pilha nunca precisa crescer.
    public Pilha(){
        cartas = new Carta[108];
        quantidade = 0;
    }

    // Coloca a carta no topo (posição quantidade). Se estiver cheia, ignora.
    public void empilhar(Carta carta){
        if(quantidade < cartas.length){
            cartas[quantidade] = carta;
            quantidade++;
        }
    }

    // Retira e devolve a carta do topo; devolve null se a pilha estiver vazia.
    public Carta desempilhar(){
        if(quantidade > 0){
            quantidade--;
            Carta topo = cartas[quantidade];
            cartas[quantidade] = null;
            return topo;
        }
        return null;
    }

    // Só consulta o topo, sem retirar.
    public Carta verTopo(){
        if(quantidade > 0){
            return cartas[quantidade - 1];
        }
        return null;
    }

    // Quantas cartas há na pilha.
    public int getQuantidade(){
        return quantidade;
    }
}
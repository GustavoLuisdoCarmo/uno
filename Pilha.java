public class Pilha {
    private Carta[] cartas;
    private int quantidade;

    public Pilha(){
        cartas = new Carta[108];
        quantidade = 0;
    }

    public void empilhar(Carta carta){
        if(quantidade < cartas.length){
            cartas[quantidade] = carta;
            quantidade++;
        }
    }

    public Carta desempilhar(){
        if(quantidade > 0){   // corrigido: era "< 0"
            quantidade--;
            Carta topo = cartas[quantidade];
            cartas[quantidade] = null;
            return topo;
        }
        return null;
    }

    public Carta verTopo(){
        if(quantidade > 0){
            return cartas[quantidade - 1];
        }
        return null;
    }

    public int getQuantidade(){
        return quantidade;
    }
}
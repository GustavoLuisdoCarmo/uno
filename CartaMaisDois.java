/*
 * CartaMaisDois: herda de Carta e muda só o efeito.
 */
public class CartaMaisDois extends Carta  {
    // Recebe só a cor; o valor é sempre "+2".
    public CartaMaisDois(String cor){
        super(cor, "+2");
    }
    
    // O próximo compra 2 cartas e também perde a vez.
    @Override
    public void aplicarEfeito(Jogo jogo){
        jogo.comprarParaProximo(2);
        jogo.pularProximo();
    }
}
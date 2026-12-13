public class CartaMaisDois extends Carta  {
    public CartaMaisDois(String cor){
        super(cor, "+2");
    }
    
    @Override
    public void aplicarEfeito(Jogo jogo){
        jogo.comprarParaProximo(2);
        jogo.pularProximo();
    }
}
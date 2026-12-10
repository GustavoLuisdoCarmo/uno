public class CartaBloqueio extends Carta{
    public CartaBloqueio(String cor){
        super(cor, "Bloqueio");
    }

    @Override
    public void aplicarEfeito(Jogo jogo){
        jogo.pularProximo();
    }
}
public class CartaMaisQuatro extends Carta{

    public CartaMaisQuatro(){
        super("Sem cor", "Coringa +4");
    }
    
    @Override
    public void aplicarEfeito(Jogo jogo){
        jogo.comprarParaProximo(4);
        jogo.pularProximo();
        jogo.solicitarCor();
    }
}
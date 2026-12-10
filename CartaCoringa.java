public class CartaCoringa extends Carta {
    public CartaCoringa(){
        super("Sem cor", "Coringa");
    }
    
    @Override
    public void aplicarEfeito(Jogo jogo){
        jogo.solicitarCor();
    }
}
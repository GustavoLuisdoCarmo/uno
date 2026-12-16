/*
 * CartaCoringa: troca a cor que está valendo.
 */
public class CartaCoringa extends Carta {
    // Não recebe parâmetro: nasce sem cor.
    public CartaCoringa(){
        super("Sem cor", "Coringa");
    }
    
    // Quem jogou escolhe a nova cor.
    @Override
    public void aplicarEfeito(Jogo jogo){
        jogo.solicitarCor();
    }
}
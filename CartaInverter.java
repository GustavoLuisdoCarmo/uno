public class CartaInverter extends Carta {

    public CartaInverter(String cor){
        super(cor, "Inverter");
    }
    
    @Override
    public void aplicarEfeito(Jogo jogo){
        jogo.inverterSentido();
    }
}
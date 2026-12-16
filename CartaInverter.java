/*
 * CartaInverter: herda de Carta e muda só o efeito.
 */
public class CartaInverter extends Carta {

    // Recebe só a cor; o valor é sempre "Inverter".
    public CartaInverter(String cor){
        super(cor, "Inverter");
    }
    
    // Troca o sentido da rodada.
    @Override
    public void aplicarEfeito(Jogo jogo){
        jogo.inverterSentido();
    }
}
/*
 * CartaMaisQuatro: o próximo compra 4 e perde a vez, e a cor é trocada.
 */
public class CartaMaisQuatro extends Carta{

    // Também nasce sem cor.
    public CartaMaisQuatro(){
        super("Sem cor", "Coringa +4");
    }
    
    // A ordem importa: as cartas vão para o próximo, ele é marcado para
    // perder a vez e por último quem jogou escolhe a cor.
    @Override
    public void aplicarEfeito(Jogo jogo){
        jogo.comprarParaProximo(4);
        jogo.pularProximo();
        jogo.solicitarCor();
    }
}
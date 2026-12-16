/*
 * CartaBloqueio: herda de Carta e muda só o efeito.
 */
public class CartaBloqueio extends Carta{
    // super() chama o construtor de Carta com o valor já fixo.
    public CartaBloqueio(String cor){
        super(cor, "Bloqueio");
    }

    // O próximo jogador perde a vez.
    @Override
    public void aplicarEfeito(Jogo jogo){
        jogo.pularProximo();
    }
}
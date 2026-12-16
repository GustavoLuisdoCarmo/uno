import java.util.Random;

/*
 * Baralho: o monte de compra.
 */
public class Baralho {
    private Carta[] cartas;
    private int quantidade;

    // Monta as 108 cartas: em cada uma das 4 cores há um "0", dois de cada
    // de "1" a "9" e dois de cada especial (25 por cor, 100 no total),
    // mais 4 Coringas e 4 Coringas +4.
    public Baralho() {
        cartas = new Carta[108];
        quantidade = 0;

        String[] cores = {"Vermelho", "Amarelo", "Azul", "Verde"};
        String[] simbolos = {"Bloqueio", "Inverter", "+2"};

        for (String cor : cores) {
            // o zero aparece uma vez só por cor
            adicionar(cor, "0");
            for (int i = 1; i <= 9; i++) {
                adicionar(cor, "" + i);
                adicionar(cor, "" + i);
            }
            for (String simbolo : simbolos) {
                adicionar(cor, simbolo);
                adicionar(cor, simbolo);
            }
        }

        for (int i = 0; i < 4; i++) {
            adicionar("Sem cor", "Coringa");
            adicionar("Sem cor", "Coringa +4");
        }
    }

    // É uma "fábrica": escolhe a subclasse pelo valor, e o resto do jogo
    // trata todas como Carta.
    public void adicionar(String cor, String valor) {
        if (quantidade >= cartas.length) {
            return;
        }

        Carta nova;
        if (valor.equals("Bloqueio")) {
            nova = new CartaBloqueio(cor);
        } else if (valor.equals("Inverter")) {
            nova = new CartaInverter(cor);
        } else if (valor.equals("+2")) {
            nova = new CartaMaisDois(cor);
        } else if (valor.equals("Coringa")) {
            nova = new CartaCoringa();
        } else if (valor.equals("Coringa +4")) {
            nova = new CartaMaisQuatro();
        } else {
            nova = new Carta(cor, valor);
        }

        cartas[quantidade] = nova;
        quantidade++;
    }

    // Tira a carta do fim do vetor (o topo do monte); null se acabou.
    public Carta comprar() {
        if (quantidade == 0) {
            return null;
        }
        Carta c = cartas[quantidade - 1];
        cartas[quantidade - 1] = null;
        quantidade--;
        return c;
    }

    // Percorre do fim para o começo, trocando cada posição i por uma
    // posição sorteada entre 0 e i. Toda ordem tem a mesma chance.
    // Algoritmo de Fisher-Yates.
    public void embaralhar() {
        Random sorteio = new Random();

        for (int i = quantidade - 1; i > 0; i--) {
            int j = sorteio.nextInt(i + 1);

            Carta temp = cartas[i];
            cartas[i] = cartas[j];
            cartas[j] = temp;
        }
    }

    // Devolve ao monte uma carta que já existe, sem criar outra.
    // Usado na carta inicial e na reposição do monte.
    public void receberCarta(Carta carta) {
        if (carta != null && quantidade < cartas.length) {
            cartas[quantidade] = carta;
            quantidade++;
        }
    }

    // Quantas cartas restam no monte.
    public int getQuantidade() {
        return this.quantidade;
    }
}
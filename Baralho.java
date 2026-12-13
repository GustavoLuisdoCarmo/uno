import java.util.Random;

public class Baralho {
    private Carta[] cartas;
    private int quantidade;

    // Construtor do Baralho
    public Baralho() {
        cartas = new Carta[108];
        quantidade = 0;

        String[] cores = {"Vermelho", "Amarelo", "Azul", "Verde"};
        String[] simbolos = {"Bloqueio", "Inverter", "+2"};

        for (String cor : cores) {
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

    // Cria carta do tipo certo e coloca na proxima posicao livre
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

    // Funcao de Comprar as Cartas
    public Carta comprar() {
        if (quantidade == 0) {
            return null;
        }
        Carta c = cartas[quantidade - 1];
        cartas[quantidade - 1] = null;
        quantidade--;
        return c;
    }

    // Funcao de Embaralhar usando Fisher-Yates
    public void embaralhar() {
        Random sorteio = new Random();

        for (int i = quantidade - 1; i > 0; i--) {
            int j = sorteio.nextInt(i + 1);

            Carta temp = cartas[i];
            cartas[i] = cartas[j];
            cartas[j] = temp;
        }
    }

    // Devolve ao baralho uma carta que ja existe sem criar outra
    public void receberCarta(Carta carta) {
        if (carta != null && quantidade < cartas.length) {
            cartas[quantidade] = carta;
            quantidade++;
        }
    }

    public int getQuantidade() {
        return this.quantidade;
    }
}
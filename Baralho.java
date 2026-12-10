import java.util.Random;

public class Baralho{
    private Carta[] cartas;
    private int quantidade;

    //Construtor do Baraio
    public Baralho(){
        cartas = new Carta[108];
        quantidade = 0;

        String[] cores = {"Vermelho" , "Amarelo" , "Azul", "Verde"};
        String[] simbolos = {"Bloqueio", "Inverter" , "+2"};
        for(String cor: cores){
            adicionar(cor, "0");
            for(int i = 1; i <= 9 ; i++){
                adicionar(cor, "" + i);
                adicionar(cor, "" + i);
            }
            for(String simbolo : simbolos){
                adicionar(cor,simbolo);
                adicionar(cor,simbolo);
            }
        }
        for(int i = 0; i < 4; i++){
            adicionar("Sem cor", "Coringa");
            adicionar("Sem cor", "Coringa +4");
        }
    }

    //Cria carta do tipo certo e coloca na proxima posição livre    
    public void adicionar(String cor , String valor){
        Carta nova;
        if(valor.equals("Bloqueio")){
            nova = new CartaBloqueio(cor);
        } else if(valor.equals("Inverter")){
            nova = new CartaInverter(cor);
        } else if(valor.equals("+2")){
            nova = new CartaMaisDois(cor);
        } else if(valor.equals("Coringa")){
            nova = new CartaCoringa();
        } else if(valor.equals("Coringa +4")){
            nova = new CartaMaisQuatro();
        } else{
            nova = new Carta(cor,valor);
        }

        cartas[quantidade] = new Carta(cor,valor);
        quantidade++;
    }

    //Função de Comprar as Cartas
    public Carta comprar(){
        if(quantidade == 0){
            return null;
        }
        Carta c = cartas[quantidade - 1];
        quantidade--;
        return c;
    }

    //Função de Embaraiar od baguio
    public void embaralhar(){
        Random sorteio = new Random();

        for(int k = 0; k < 500; k++){
            int i = sorteio.nextInt(108);
            int j = sorteio.nextInt(108);

            Carta temp = cartas[i];
            cartas[i] = cartas[j];
            cartas[j] = temp;
        }
    }

    //Devolve ao baralho uma carta que ja existe sem criar outra
    public void receberCarta(Carta carta){
        if(quantidade < cartas.length){
            cartas[quantidade] = carta;
            quantidade++;
        }
    }

    public int getQuantidade(){
        return this.quantidade;
    }

}
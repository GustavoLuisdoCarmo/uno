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


    public void adicionar(String cor , String valor){
        cartas[quantidade] = new Carta(cor,valor);
        quantidade++;
    }

    public int getQuantidade(){
        return this.quantidade;
    }

}
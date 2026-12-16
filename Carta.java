/*
 * Carta: classe base de todas as cartas. As numéricas usam ela diretamente;
 * as especiais herdam dela.
 */
public  class Carta{
    // Atributos privados (encapsulamento): de fora, só dá para ler pelos getters.
    // cor: "Vermelho", "Amarelo", "Verde", "Azul" ou "Sem cor" (coringas).
    // valor: "0" a "9", "Bloqueio", "Inverter", "+2", "Coringa" ou "Coringa +4".
    private String cor;
    private String valor;

    // Construtor: depois de criada, a carta não muda mais.
    public Carta(String cor, String valor){
    this.cor = cor;
    this.valor = valor; 
}

public String getCor(){
    return this.cor;
}

public String getValor(){
    return this.valor;
}

// Texto usado nas mensagens, ex.: "Azul 7".
public String mostrar(){
    return cor + " " + valor;
}   



// Efeito da carta. Na carta numérica não faz nada.
// As cartas especiais sobrescrevem este método (polimorfismo).
public void aplicarEfeito(Jogo jogo){
    
}
}




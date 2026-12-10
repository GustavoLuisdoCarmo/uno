public  class Carta{
    private String cor;
    private String valor;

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

public String mostrar(){
    return cor + " " + valor;
}   

}

public void aplicarEfeito(Jogo jogo){
    
}





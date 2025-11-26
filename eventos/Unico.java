public class Unico extends Evento {
    private int qtdePessoas;
    
    public Unico(int qtdeHoras, int qtdePessoas) {
        super('U', qtdeHoras);
        this.qtdePessoas = qtdePessoas;
    }
    
    // Calcula: qtde de pessoas * qtde de horas * R$ 10,00
    @Override
    public double computaValor() {
        return qtdePessoas * getQtdeHoras() * 10.0;
    }
    
    public int getQtdePessoas() {
        return qtdePessoas;
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Pessoas: " + qtdePessoas;
    }
}
public abstract class Evento implements IEvento {
    private int idEvento;
    private char tipoEvento;
    private int qtdeHoras;
    private double valorEvento;
    
    // Contador estático para gerar IDs únicos
    private static int contadorId = 1;
    
    public Evento(char tipoEvento, int qtdeHoras) {
        this.idEvento = contadorId++;
        this.tipoEvento = tipoEvento;
        this.qtdeHoras = qtdeHoras;
        this.valorEvento = computaValor();
    }
    
    // Método abstrato a ser implementado pelas subclasses
    @Override
    public abstract double computaValor();
    
    public int getIdEvento() {
        return idEvento;
    }
    
    public char getTipoEvento() {
        return tipoEvento;
    }
    
    public int getQtdeHoras() {
        return qtdeHoras;
    }
    
    public double getValorEvento() {
        return valorEvento;
    }
    
    @Override
    public String toString() {
        return "ID: " + idEvento + 
               " | Tipo: " + tipoEvento + 
               " | Horas: " + qtdeHoras + 
               " | Valor: R$ " + String.format("%.2f", valorEvento);
    }
}
public class Recorrente extends Evento {
    private char frequencia;
    private int qtdeEventos;
    
    public Recorrente(int qtdeHoras, char frequencia, int qtdeEventos) {
        super('R', qtdeHoras);
        this.frequencia = frequencia;
        this.qtdeEventos = qtdeEventos;
    }
    
    // Calcula baseado na quantidade de eventos
    // Até 8 eventos: qtde de horas * qtde de eventos * R$ 80,00
    // Após 8 eventos: qtde de horas * qtde de eventos * R$ 70,00
    @Override
    public double computaValor() {
        if (qtdeEventos <= 8) {
            return getQtdeHoras() * qtdeEventos * 80.0;
        } else {
            return getQtdeHoras() * qtdeEventos * 70.0;
        }
    }
    
    public char getFrequencia() {
        return frequencia;
    }
    
    public int getQtdeEventos() {
        return qtdeEventos;
    }
    
    @Override
    public String toString() {
        return super.toString() + 
               " | Frequência: " + frequencia + 
               " | Qtde Eventos: " + qtdeEventos;
    }
}
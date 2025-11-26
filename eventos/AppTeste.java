import java.util.ArrayList;
import java.util.List;

public class AppTeste {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE EVENTOS ===\n");
        
        // Declarar e instanciar objeto de evento único
        System.out.println("--- Criando Evento Único ---");
        Evento eventoUnico = new Unico(4, 50);
        System.out.println("✓ Evento único criado: " + eventoUnico.toString());
        System.out.println();
        
        // Declarar e instanciar objeto de evento recorrente
        System.out.println("--- Criando Evento Recorrente ---");
        Evento eventoRecorrente = new Recorrente(3, 'S', 10);
        System.out.println("✓ Evento recorrente criado: " + eventoRecorrente.toString());
        System.out.println();
        
        // Adicionar os objetos em uma lista
        System.out.println("--- Adicionando eventos na lista ---");
        List<Evento> listaEventos = new ArrayList<>();
        listaEventos.add(eventoUnico);
        listaEventos.add(eventoRecorrente);
        System.out.println("✓ " + listaEventos.size() + " eventos adicionados à lista");
        System.out.println();
        
        // Mostrar os objetos armazenados na lista
        System.out.println("--- Eventos Cadastrados ---");
        for (Evento evento : listaEventos) {
            System.out.println(evento.toString());
        }
        
        System.out.println("\n=== FIM ===");
    }
}
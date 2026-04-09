import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {
        // Lista de Forma (Polimorfismo: aceita qualquer subclasse de Forma)
        List<forma> listaFormas = new ArrayList<>();

        // Adicionando instâncias
        listaFormas.add(new circulo(5.0));
        listaFormas.add(new retangulo(10.0, 4.0));
        listaFormas.add(new trianguloe(6.0));

        System.out.println("=== Relatório de Formas Geométricas ===\n");

        // Percorrendo a lista e chamando os métodos polimórficos
        for (forma f : listaFormas) {
            f.exibirInformacoes(); 
            // O Java sabe em tempo de execução qual calcularArea() chamar!
        }
    }
}

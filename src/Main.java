import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@FunctionalInterface
interface FiltroNome {
    boolean testar(String nome);
}

public class Main {
    public static void main(String[] args) {

        List<String> nomes = new ArrayList<>();
        nomes.add("Joao");
        nomes.add("Maria");
        nomes.add("Pedro");
        nomes.add("Antonio");
        nomes.add("Juanito");
        nomes.add("Marcos");
        nomes.add("Marcelo");

        FiltroNome filtro = n -> n.toLowerCase().startsWith("a");

        List<String> nomesComA = nomes.stream()
                .filter(n -> filtro.testar(n))
                .collect(Collectors.toList());

        System.out.println("Nomes com A:");
        nomesComA.forEach(System.out::println);
    }
}
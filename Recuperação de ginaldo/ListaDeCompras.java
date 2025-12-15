import java.util.ArrayList;
import java.util.List;

public class ListaDeCompras {
    public static void main(String[] args) {

        List<String> lista = new ArrayList<>();

        lista.add("Arroz");
        lista.add("Feijão");
        lista.add("Leite");
        lista.add("Pão");

        lista.forEach(item -> System.out.println("- " + item));
    }
}

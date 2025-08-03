import java.util.LinkedList;

public class HolaMundo {
    public static void main(String[] args) {
        LinkedList<String> lista = new LinkedList<>();
        lista.add("Hola");
        lista.add("Mundo");

        for (String palabra : lista) {
            System.out.println(palabra);
        }
    }
}

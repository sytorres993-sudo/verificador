import java.util.*;
import java.util.function.Supplier;
import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        // Prueba con StringBuilder
        GeneradorPares<StringBuilder> generador = new GeneradorPares<>(StringBuilder::new);
        List<StringBuilder> lista = generador.generar(3);

        for (int i = 0; i < lista.size(); i++) {
            StringBuilder sb = lista.get(i);
            sb.append(" - elemento ").append(i + 1);
            // Imprimimos el contenido y el id de la instancia para mostrar que son objetos distintos
            System.out.println("[" + i + "] " + sb + " (id=" + System.identityHashCode(sb) + ")");
        }
    }

    // Clase genérica que usa un Supplier<T> como factoría
    public static class GeneradorPares<T> {
        private final Supplier<T> supplier;

        public GeneradorPares(Supplier<T> supplier) {
            this.supplier = Objects.requireNonNull(supplier, "supplier no puede ser nulo");
        }

        public List<T> generar(int n) {
            if (n < 0) {
                throw new IllegalArgumentException("n no puede ser negativo: " + n);
            }
            List<T> resultado = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                resultado.add(supplier.get());
            }
            return resultado;
        }
    }
}

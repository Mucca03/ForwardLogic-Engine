package proyecto;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GrafoInferencia {
    private Map<String, Set<String>> relaciones;

    public GrafoInferencia() {
        this.relaciones = new HashMap<>();
    }

    public void agregarNodo(String nodo) {
        relaciones.put(nodo, new HashSet<>());
    }

    public void agregarArista(String origen, String destino) {
        if (!relaciones.containsKey(origen)) {
            agregarNodo(origen);
        }
        if (!relaciones.containsKey(destino)) {
            agregarNodo(destino);
        }
        relaciones.get(origen).add(destino);
    }
    // Otros métodos según sea necesario
}



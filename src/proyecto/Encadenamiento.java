package proyecto;

import java.awt.List;
import java.util.ArrayList;

public class Encadenamiento {
    private GrafoInferencia grafo;
    private String[][] matriz; // Se mantiene para compatibilidad con métodos existentes
    private String[] inferencia;
    private int[] contarCondiciones;
    private int[] comparaCondiciones;

    public Encadenamiento(String[][] matriz) {
        this.matriz = matriz;
        this.grafo = new GrafoInferencia();
    }

    public void inferencias(int num, String condicion[][]) {

    this.matriz = condicion;   // ASIGNACIÓN QUE TE FALTABA

    inferencia = new String[num];
    contarCondiciones = new int[num];
    comparaCondiciones = new int[num];

    for (int fila = 0; fila < condicion.length; fila++) {
        String regla = "SI ";
        int cont = 0;

        for (int columna = 0; columna < condicion[fila].length - 1; columna++) {
            String aux2 = condicion[fila][columna];
            if (!aux2.equals("")) {
                if (cont > 0) regla += " Y ";
                regla += aux2 + " ";
                cont++;
                grafo.agregarArista(aux2, condicion[fila][condicion[fila].length - 1]);
            }
        }

        contarCondiciones[fila] = cont;
        regla += "ENTONCES " + condicion[fila][condicion[fila].length - 1];
        inferencia[fila] = regla;
    }
}

    
    public void condicionesPorLinea(String matriz[][], int num) {
        // Este método ya no es necesario con la implementación basada en grafos
    }
    
    public void encadenamientoHD(ArrayList<String> memoria, List lista, List lista2, int contt1) {
        ArrayList<String> nuevaMemoria  = new ArrayList();
        boolean estado = false;
        
        do {
            for (String mem : memoria) {
                comparar(mem, lista, lista2, nuevaMemoria, contt1);
            }
            
            if (nuevaMemoria.size() == 0) {
                estado = true;
            } else {
                memoria.clear();
                memoria.addAll(nuevaMemoria);
                nuevaMemoria.clear();
            }
        } while (!estado);
    }
    
    public void comparar(String valor, List lista, List lista2, ArrayList<String> nuevaMemoria, int contt1) {
        for (int i = 0; i < contt1; i++) {
            for (int j = 0; j < 14; j++) {
                if (matriz[i][j].equals(valor)) {
                    comparaCondiciones[i] = 1 + comparaCondiciones[i];
                }
            }
            
            if (contarCondiciones[i] == comparaCondiciones[i]) {
                lista.add("Regla " + (i + 1));
                lista.add("           " + inferencia[i]);
                lista2.add(matriz[i][14]);
                nuevaMemoria.add(matriz[i][14]);
                contarCondiciones[i] = 10;
            }
        }
    }
}



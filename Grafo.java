import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class Grafo {
    private final boolean[][] matrizAdyacencia;

    public Grafo(int cantidadVertices) {
        if (cantidadVertices < 0) {
            throw new IllegalArgumentException("La cantidad de vertices no puede ser negativa.");
        }
        matrizAdyacencia = new boolean[cantidadVertices][cantidadVertices];
    }

    public void addEdge(int origen, int destino) {
        validarVertice(origen);
        validarVertice(destino);
        matrizAdyacencia[origen][destino] = true;
        matrizAdyacencia[destino][origen] = true;
    }

    public List<Integer> bfs(int inicio) {
        validarVertice(inicio);
        boolean[] visitado = new boolean[matrizAdyacencia.length];
        List<Integer> recorrido = new ArrayList<>();
        ArrayDeque<Integer> cola = new ArrayDeque<>();

        visitado[inicio] = true;
        cola.add(inicio);

        while (!cola.isEmpty()) {
            int actual = cola.remove();
            recorrido.add(actual);

            for (int vecino = 0; vecino < matrizAdyacencia.length; vecino++) {
                if (matrizAdyacencia[actual][vecino] && !visitado[vecino]) {
                    visitado[vecino] = true;
                    cola.add(vecino);
                }
            }
        }
        return recorrido;
    }

    public List<Integer> dfs(int inicio) {
        validarVertice(inicio);
        boolean[] visitado = new boolean[matrizAdyacencia.length];
        List<Integer> recorrido = new ArrayList<>();
        dfsDesde(inicio, visitado, recorrido);
        return recorrido;
    }

    private void dfsDesde(int actual, boolean[] visitado, List<Integer> recorrido) {
        visitado[actual] = true;
        recorrido.add(actual);

        for (int vecino = 0; vecino < matrizAdyacencia.length; vecino++) {
            if (matrizAdyacencia[actual][vecino] && !visitado[vecino]) {
                dfsDesde(vecino, visitado, recorrido);
            }
        }
    }

    private void validarVertice(int vertice) {
        if (vertice < 0 || vertice >= matrizAdyacencia.length) {
            throw new IllegalArgumentException("Vertice fuera del rango del grafo: " + vertice);
        }
    }

    public static void main(String[] args) {
        Grafo grafo = new Grafo(5);
        grafo.addEdge(0, 1);
        grafo.addEdge(0, 2);
        grafo.addEdge(1, 3);
        grafo.addEdge(1, 4);
        grafo.addEdge(2, 4);

        System.out.println("Recorrido BFS: " + grafo.bfs(0));
        System.out.println("Recorrido DFS: " + grafo.dfs(0));
    }
}

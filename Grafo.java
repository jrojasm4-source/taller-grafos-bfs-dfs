import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

// Grafo no dirigido representado mediante una matriz de adyacencia.
public class Grafo {
    // matrizAdyacencia[a][b] es true cuando existe una arista entre a y b.
    private final boolean[][] matrizAdyacencia;

    // Crea un grafo con vertices numerados desde 0 hasta cantidadVertices - 1.
    public Grafo(int cantidadVertices) {
        if (cantidadVertices < 0) {
            throw new IllegalArgumentException("La cantidad de vertices no puede ser negativa.");
        }
        matrizAdyacencia = new boolean[cantidadVertices][cantidadVertices];
    }

    // Agrega una arista en ambas direcciones porque el grafo no es dirigido.
    public void addEdge(int origen, int destino) {
        validarVertice(origen);
        validarVertice(destino);
        matrizAdyacencia[origen][destino] = true;
        matrizAdyacencia[destino][origen] = true;
    }

    // Recorre el grafo por niveles usando una cola.
    public List<Integer> bfs(int inicio) {
        validarVertice(inicio);
        boolean[] visitado = new boolean[matrizAdyacencia.length];
        List<Integer> recorrido = new ArrayList<>();
        ArrayDeque<Integer> cola = new ArrayDeque<>();

        // Se marca al insertar para evitar agregar el mismo vertice varias veces.
        visitado[inicio] = true;
        cola.add(inicio);

        while (!cola.isEmpty()) {
            int actual = cola.remove();
            recorrido.add(actual);

            // Revisa todos los posibles vecinos del vertice actual.
            for (int vecino = 0; vecino < matrizAdyacencia.length; vecino++) {
                if (matrizAdyacencia[actual][vecino] && !visitado[vecino]) {
                    visitado[vecino] = true;
                    cola.add(vecino);
                }
            }
        }
        return recorrido;
    }

    // Recorre en profundidad empezando por el vertice indicado.
    public List<Integer> dfs(int inicio) {
        validarVertice(inicio);
        boolean[] visitado = new boolean[matrizAdyacencia.length];
        List<Integer> recorrido = new ArrayList<>();
        dfsDesde(inicio, visitado, recorrido);
        return recorrido;
    }

    // Visita un vertice y luego explora recursivamente cada vecino no visitado.
    private void dfsDesde(int actual, boolean[] visitado, List<Integer> recorrido) {
        visitado[actual] = true;
        recorrido.add(actual);

        for (int vecino = 0; vecino < matrizAdyacencia.length; vecino++) {
            if (matrizAdyacencia[actual][vecino] && !visitado[vecino]) {
                dfsDesde(vecino, visitado, recorrido);
            }
        }
    }

    // Comprueba que el vertice pertenezca al rango del grafo.
    private void validarVertice(int vertice) {
        if (vertice < 0 || vertice >= matrizAdyacencia.length) {
            throw new IllegalArgumentException("Vertice fuera del rango del grafo: " + vertice);
        }
    }

    // Ejemplo: crea un grafo, agrega aristas y muestra ambos recorridos desde 0.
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

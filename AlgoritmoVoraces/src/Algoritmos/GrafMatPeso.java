package Algoritmos;

public class GrafMatPeso {
    public static final int INFINITO = 999999; 
    public int[][] matPeso;
    private int numVertices;

    public GrafMatPeso(int numVertices) {
        this.numVertices = numVertices;
        matPeso = new int[numVertices][numVertices];

        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                if (i == j)
                    matPeso[i][j] = 0;
                else
                    matPeso[i][j] = INFINITO;
            }
        }
    }

    public void insertarArista(int origen, int destino, int peso) {
        matPeso[origen][destino] = peso;
    }

    public int numeroDeVertices() {
        return numVertices;
    }
}

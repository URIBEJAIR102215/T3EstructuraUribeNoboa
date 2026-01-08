package Algoritmos;

public class CaminoMinimo {

    private int[][] Pesos;
    private int[] ultimo;
    private int[] D;
    private boolean[] F;
    private int s, n;

    public CaminoMinimo(GrafMatPeso gp, int origen) {
        n = gp.numeroDeVertices();
        s = origen;
        Pesos = gp.matPeso;
        ultimo = new int[n];
        D = new int[n];
        F = new boolean[n];
    }

    public void caminoMinimos() {
        for (int i = 0; i < n; i++) {
            F[i] = false;
            D[i] = Pesos[s][i];
            ultimo[i] = s;
        }
        F[s] = true;
        D[s] = 0;

        for (int i = 1; i < n; i++) {
            int v = minimo();
            if (v == -1) break;
            F[v] = true;

            for (int w = 0; w < n; w++) {
                if (!F[w] && Pesos[v][w] < GrafMatPeso.INFINITO) {
                    if ((D[v] + Pesos[v][w]) < D[w]) {
                        D[w] = D[v] + Pesos[v][w];
                        ultimo[w] = v;
                    }
                }
            }
        }
    }

    private int minimo() {
        int min = GrafMatPeso.INFINITO;
        int v = -1;
        for (int j = 0; j < n; j++) {
            if (!F[j] && D[j] < min) {
                min = D[j];
                v = j;
            }
        }
        return v;
    }

    public void recuperaCamino(int v) {
        if (D[v] == GrafMatPeso.INFINITO) {
            System.out.println("No hay camino desde V" + s + " a V" + v);
            return;
        }
        if (v != s) {
            recuperaCamino(ultimo[v]);
            System.out.print(" -> V" + v);
        } else {
            System.out.print("V" + s);
        }
    }

    public void mostrarDistancias() {
        System.out.println("\nDistancias minimas desde V" + s + ":");
        for (int i = 0; i < n; i++) {
            System.out.print("V" + s + " a V" + i + ": ");
            if (D[i] == GrafMatPeso.INFINITO)
                System.out.println("∞");
            else
                System.out.println(D[i]);
        }
    }
}

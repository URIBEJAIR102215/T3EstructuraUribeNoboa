package Algoritmos;

public class Ejecutable {
	public static void main(String[] args) {
		// Crear un grafo de 5 vértices (V0 a V4)
		GrafMatPeso grafo = new GrafMatPeso(5);

		// Insertar aristas con pesos (origen, destino, peso)
		grafo.insertarArista(0, 1, 10);
		grafo.insertarArista(0, 2, 3);
		grafo.insertarArista(1, 2, 1);
		grafo.insertarArista(1, 3, 2);
		grafo.insertarArista(2, 1, 4);
		grafo.insertarArista(2, 3, 8);
		grafo.insertarArista(2, 4, 2);
		grafo.insertarArista(3, 4, 7);
		grafo.insertarArista(4, 3, 9);

		// Crear objeto CaminoMinimo desde el vértice 0
		CaminoMinimo camino = new CaminoMinimo(grafo, 0);

		// Ejecutar algoritmo
		camino.caminoMinimos();

		// Mostrar distancias mínimas desde V0
		camino.mostrarDistancias();

		// Mostrar caminos mínimos desde V0 a todos los demás vértices
		for (int destino = 0; destino < 5; destino++) {
			System.out.print("Camino mínimo desde V0 a V" + destino + ": ");
			camino.recuperaCamino(destino);
			System.out.println();
		}
	}
}

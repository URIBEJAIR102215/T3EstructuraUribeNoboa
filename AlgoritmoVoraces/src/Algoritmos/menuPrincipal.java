package Algoritmos;

import java.util.Scanner;

public class  menuPrincipal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("===== MENU PRINCIPAL =====");
            System.out.println("1. Algoritmo de Camino Minimo (Dijkstra)");
            System.out.println("2. Algoritmo de Mochila Fraccionaria");
            System.out.println("3. Salir");
            System.out.print("Elija una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    ejecutarCaminoMinimo();
                    break;
                case 2:
                    ejecutarMochilaFraccionaria();
                    break;
                case 3:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
            System.out.println();
        } while (opcion != 3);

        sc.close();
    }

    private static void ejecutarCaminoMinimo() {
        GrafMatPeso grafo = new GrafMatPeso(5);

        grafo.insertarArista(0, 1, 10);
        grafo.insertarArista(0, 2, 3);
        grafo.insertarArista(1, 2, 1);
        grafo.insertarArista(1, 3, 2);
        grafo.insertarArista(2, 1, 4);
        grafo.insertarArista(2, 3, 8);
        grafo.insertarArista(2, 4, 2);
        grafo.insertarArista(3, 4, 7);
        grafo.insertarArista(4, 3, 9);

        CaminoMinimo camino = new CaminoMinimo(grafo, 0);

        long inicio = System.nanoTime();
        camino.caminoMinimos();
        long fin = System.nanoTime();

        double tiempoMs = (fin - inicio) / 1_000_000.0;
        System.out.println("Tiempo Camino Minimo: " + tiempoMs + " ms");

        camino.mostrarDistancias();

        for (int destino = 0; destino < 5; destino++) {
            System.out.print("Camino minimo desde V0 a V" + destino + ": ");
            camino.recuperaCamino(destino);
            System.out.println();
        }
    }

    private static void ejecutarMochilaFraccionaria() {
        int[] valores = {60, 100, 120};
        int[] pesos = {10, 20, 30};
        int capacidad = 50;

        long inicio = System.nanoTime();
        double resultado = MochilaFraccionaria.resolverMochilaFraccionaria(valores, pesos, capacidad);
        long fin = System.nanoTime();

        double tiempoMs = (fin - inicio) / 1_000_000.0;
        System.out.println("Valor maximo en la mochila: " + resultado);
        System.out.println("Tiempo Mochila Fraccionaria: " + tiempoMs + " ms");
    }
}

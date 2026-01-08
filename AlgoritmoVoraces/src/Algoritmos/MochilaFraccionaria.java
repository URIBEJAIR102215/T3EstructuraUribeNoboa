package Algoritmos;

public class MochilaFraccionaria {

    static class Nodo {
        int valor;
        int peso;
        double razon;
        Nodo sig;

        public Nodo(int valor, int peso) {
            this.valor = valor;
            this.peso = peso;
            this.razon = (double) valor / peso;
            this.sig = null;
        }
    }

    static class ListaOrdenada {
        private Nodo cabeza;

        public ListaOrdenada() {
            cabeza = null;
        }

        public void insertarOrdenado(int valor, int peso) {
            Nodo nuevo = new Nodo(valor, peso);

            if (cabeza == null || nuevo.razon > cabeza.razon) {
                nuevo.sig = cabeza;
                cabeza = nuevo;
                return;
            }

            Nodo actual = cabeza;
            while (actual.sig != null && actual.sig.razon >= nuevo.razon) {
                actual = actual.sig;
            }

            nuevo.sig = actual.sig;
            actual.sig = nuevo;
        }

        public Nodo getCabeza() {
            return cabeza;
        }
    }

    public static double resolverMochilaFraccionaria(int[] valores, int[] pesos, int capacidad) {

        ListaOrdenada lista = new ListaOrdenada();

        for (int i = 0; i < valores.length; i++) {
            lista.insertarOrdenado(valores[i], pesos[i]);
        }

        double valorTotal = 0.0;
        int capacidadActual = capacidad;
        Nodo actual = lista.getCabeza();

        while (actual != null && capacidadActual > 0) {

            if (actual.peso <= capacidadActual) {
                valorTotal += actual.valor;
                capacidadActual -= actual.peso;
            } else {
                valorTotal += actual.razon * capacidadActual;
                capacidadActual = 0;
            }

            actual = actual.sig;
        }

        return valorTotal;
    }
}

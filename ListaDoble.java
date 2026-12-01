/*     
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.listas;

/**
 *
 * @author jesus
 */
public class ListaDoble {

    private Nodo cabeza;
    private Nodo cola;
    private int tamanio;

    // empezamos la lista vacia con cabeza y cola en null
    public ListaDoble() {
        this.cabeza = null;
        this.cola = null;
        this.tamanio = 0;
    }

    // checa si la lista esta vacia
    public boolean estaVacia() {
        return cabeza == null;
    }

    // obtenemos el tamanio de la lista
    public int getTamanio() {
        return tamanio;
    }

    // insertamos un nodo al inicio de la lista
    public void insertarInicio(int dato) {
        Nodo nuevo = new Nodo(dato);

        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
            cabeza = nuevo;
        }

        tamanio++;
    }

    // insertamos un nodo al final usando cola
    public void insertarFinal(int dato) {
        Nodo nuevo = new Nodo(dato);

        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            nuevo.setAnterior(cola);
            cola = nuevo;
        }

        tamanio++;
    }

    // 1. insertamos un dato en una posicion especifica
    public void insertarEnPosicion(int pos, int dato) {

        // verificamos que la posicion sea valida
        if (pos < 0 || pos > tamanio) {
            System.out.println("posicion fuera de rango");
            return;
        }

        if (pos == 0) {
            insertarInicio(dato);
            return;
        }

        if (pos == tamanio) {
            insertarFinal(dato);
            return;
        }

        // avanzamos hasta llegar al nodo de la posicion indicada
        Nodo actual = cabeza;

        for (int i = 0; i < pos; i++) {
            actual = actual.getSiguiente();
        }

        Nodo nuevo = new Nodo(dato);
        Nodo ant = actual.getAnterior();

        // conectamos los enlaces anteriores y siguientes
        nuevo.setAnterior(ant);
        nuevo.setSiguiente(actual);

        ant.setSiguiente(nuevo);
        actual.setAnterior(nuevo);

        tamanio++;
    }

    // 2. eliminamos la primera aparicion del valor buscado
    public boolean eliminarPorValor(int x) {

        if (estaVacia()) {
            return false;
        }

        Nodo actual = cabeza;

        // buscamos el valor dentro de la lista
        while (actual != null && actual.getDato() != x) {
            actual = actual.getSiguiente();
        }

        // si llega a null significa que no encontramos el valor
        if (actual == null) {
            return false;
        }

        // verificamos si era el unico elemento
        if (actual == cabeza && actual == cola) {
            cabeza = null;
            cola = null;

        } else if (actual == cabeza) {

            // eliminamos el primer nodo
            cabeza = cabeza.getSiguiente();
            cabeza.setAnterior(null);

        } else if (actual == cola) {

            // eliminamos el ultimo nodo
            cola = cola.getAnterior();
            cola.setSiguiente(null);

        } else {

            // eliminamos un nodo que esta en medio
            actual.getAnterior().setSiguiente(actual.getSiguiente());
            actual.getSiguiente().setAnterior(actual.getAnterior());
        }

        // desconectamos el nodo eliminado
        actual.setAnterior(null);
        actual.setSiguiente(null);

        tamanio--;
        return true;
    }

    // 3. eliminamos el nodo de una posicion y regresamos su dato
    public int eliminarEnPosicion(int pos) {

        // verificamos que la posicion exista
        if (estaVacia() || pos < 0 || pos >= tamanio) {
            System.out.println("posicion fuera de rango");
            return -1;
        }

        Nodo actual = cabeza;

        // avanzamos hasta encontrar la posicion indicada
        for (int i = 0; i < pos; i++) {
            actual = actual.getSiguiente();
        }

        int datoEliminado = actual.getDato();

        // verificamos si era el unico elemento
        if (actual == cabeza && actual == cola) {
            cabeza = null;
            cola = null;

        } else if (actual == cabeza) {

            // eliminamos la cabeza
            cabeza = cabeza.getSiguiente();
            cabeza.setAnterior(null);

        } else if (actual == cola) {

            // eliminamos la cola
            cola = cola.getAnterior();
            cola.setSiguiente(null);

        } else {

            // conectamos los nodos que estaban antes y despues
            actual.getAnterior().setSiguiente(actual.getSiguiente());
            actual.getSiguiente().setAnterior(actual.getAnterior());
        }

        // desconectamos el nodo eliminado
        actual.setAnterior(null);
        actual.setSiguiente(null);

        tamanio--;

        return datoEliminado;
    }

    // 4. eliminamos el ultimo nodo utilizando cola
    public boolean eliminarUltimo() {

        if (estaVacia()) {
            return false;
        }

        // verificamos si solamente existe un elemento
        if (cabeza == cola) {
            cabeza = null;
            cola = null;

        } else {

            cola = cola.getAnterior();
            cola.setSiguiente(null);
        }

        tamanio--;
        return true;
    }

    // 5. insertamos un dato manteniendo la lista ordenada
    public void insertarOrdenado(int dato) {

        // si esta vacia o el dato es menor que la cabeza
        if (estaVacia() || dato <= cabeza.getDato()) {
            insertarInicio(dato);
            return;
        }

        // si el dato es mayor o igual que la cola
        if (dato >= cola.getDato()) {
            insertarFinal(dato);
            return;
        }

        // buscamos el primer nodo que tenga un dato mayor o igual
        Nodo actual = cabeza;

        while (actual != null && actual.getDato() < dato) {
            actual = actual.getSiguiente();
        }

        Nodo nuevo = new Nodo(dato);
        Nodo ant = actual.getAnterior();

        // conectamos el nuevo nodo entre los dos nodos existentes
        nuevo.setAnterior(ant);
        nuevo.setSiguiente(actual);

        ant.setSiguiente(nuevo);
        actual.setAnterior(nuevo);

        tamanio++;
    }

    // mostramos la lista desde cabeza hasta cola
    public void mostrarAdelante() {

        if (estaVacia()) {
            System.out.println("lista vacia");
            return;
        }

        System.out.print("adelante: ");

        Nodo actual = cabeza;

        while (actual != null) {
            System.out.print(actual.getDato());

            if (actual.getSiguiente() != null) {
                System.out.print(" <-> ");
            }

            actual = actual.getSiguiente();
        }

        System.out.println(" | tamanio: " + tamanio);
    }

    // mostramos la lista desde cola hasta cabeza
    public void mostrarAtras() {

        if (estaVacia()) {
            System.out.println("lista vacia");
            return;
        }

        System.out.print("atras: ");

        Nodo actual = cola;

        while (actual != null) {
            System.out.print(actual.getDato());

            if (actual.getAnterior() != null) {
                System.out.print(" <-> ");
            }

            actual = actual.getAnterior();
        }

        System.out.println();
    }
}

    


   
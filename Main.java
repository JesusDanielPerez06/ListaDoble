/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.uthh.edd.unidad2.listas;

/**
 *
 * @author jesus
 */
public class Main {
    public static void main(String[] args) {

        ListaDoble lista = new ListaDoble();

        System.out.println("======================================");
        System.out.println("       PRUEBAS DE LISTA DOBLE");
        System.out.println("======================================");

        // PRUEBA 1: insertar ordenadamente
        System.out.println("\nPRUEBA 1: INSERTAR ORDENADO");

        int[] datos = {30, 10, 50, 20, 40};

        for (int i = 0; i < datos.length; i++) {
            lista.insertarOrdenado(datos[i]);
        }

        lista.mostrarAdelante();
        lista.mostrarAtras();

        // PRUEBA 2: insertar al inicio y en medio
        System.out.println("\nPRUEBA 2: INSERTAR EN POSICION");

        lista.insertarEnPosicion(0, 5);
        lista.insertarEnPosicion(3, 25);

        lista.mostrarAdelante();
        lista.mostrarAtras();

        // PRUEBA 3: insertar al final mediante posicion
        System.out.println("\nPRUEBA 3: INSERTAR AL FINAL");

        lista.insertarEnPosicion(lista.getTamanio(), 60);

        lista.mostrarAdelante();
        lista.mostrarAtras();

        // PRUEBA 4: eliminar por valor
        System.out.println("\nPRUEBA 4: ELIMINAR POR VALOR");

        System.out.println("eliminar el 25: " + lista.eliminarPorValor(25));
        System.out.println("eliminar el 100: " + lista.eliminarPorValor(100));

        lista.mostrarAdelante();
        lista.mostrarAtras();

        // PRUEBA 5: eliminar en posicion
        System.out.println("\nPRUEBA 5: ELIMINAR EN POSICION");

        System.out.println("dato eliminado: " + lista.eliminarEnPosicion(2));

        lista.mostrarAdelante();
        lista.mostrarAtras();

        // PRUEBA 6: eliminar el ultimo
        System.out.println("\nPRUEBA 6: ELIMINAR ULTIMO");

        System.out.println("eliminar ultimo: " + lista.eliminarUltimo());

        lista.mostrarAdelante();
        lista.mostrarAtras();

        // PRUEBA 7: posiciones invalidas
        System.out.println("\nPRUEBA 7: VALIDAR POSICIONES");

        lista.insertarEnPosicion(20, 99);
        lista.eliminarEnPosicion(-1);
        lista.eliminarEnPosicion(50);

        lista.mostrarAdelante();

        // PRUEBA 8: eliminar todos los elementos
        System.out.println("\nPRUEBA 8: VACIAR LA LISTA");

        while (!lista.estaVacia()) {
            lista.eliminarUltimo();
        }

        lista.mostrarAdelante();

        System.out.println("lista vacia: " + lista.estaVacia());
        System.out.println("tamanio: " + lista.getTamanio());

        // PRUEBA 9: insertar y eliminar un solo elemento
        System.out.println("\nPRUEBA 9: UN SOLO ELEMENTO");

        lista.insertarInicio(100);

        lista.mostrarAdelante();
        lista.mostrarAtras();

        System.out.println("eliminar ultimo: " + lista.eliminarUltimo());

        lista.mostrarAdelante();

        // PRUEBA 10: operaciones con lista vacia
        System.out.println("\nPRUEBA 10: LISTA VACIA");

        System.out.println("eliminar por valor: " + lista.eliminarPorValor(100));
        System.out.println("eliminar ultimo: " + lista.eliminarUltimo());

        lista.eliminarEnPosicion(0);

        lista.mostrarAdelante();

        System.out.println("\n======================================");
        System.out.println("       FIN DE LAS PRUEBAS");
        System.out.println("======================================");
    }
}


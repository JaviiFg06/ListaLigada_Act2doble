package com.uthh.edd.unidad2.listaDoble;

import java.util.Scanner;

/**
 *
 * @author Javier de Jesus
 */
public class Main {

    private static int pasadas = 0;
    private static int falladas = 0;

    private static void verificar(String prueba, String esperado, String obtenido) {
        boolean ok = esperado.equals(obtenido);
        if (ok) {
            pasadas++;
        } else {
            falladas++;
        }
        System.out.println((ok ? "  [OK]    " : "  [FALLO] ") + prueba
                + (ok ? "" : "  -> esperado: " + esperado + " | obtenido: " + obtenido));
    }

    private static void verificarLista(String prueba, listaDoble l, String adelante, String atras, int tam) {
        verificar(prueba + " (adelante)", adelante, l.imprimirAdelante());
        verificar(prueba + " (atras)", atras, l.imprimirAtras());
        verificar(prueba + " (tamanio)", String.valueOf(tam), String.valueOf(l.getTamanio()));
        verificar(prueba + " (enlaces)", "true", String.valueOf(l.verificarEnlaces()));
    }

    private static void titulo(String t) {
        System.out.println("\n=== " + t + " ===");
    }

    private static void bateriaDePruebas() {
        listaDoble l = new listaDoble();

        titulo("1. insertarEnPosicion");
        l.insertarEnPosicion(0, 20);   // lista vacia
        verificarLista("En lista vacia", l, "null <-> [20] <-> null", "null <-> [20] <-> null", 1);
        l.insertarEnPosicion(0, 10);   // inicio
        verificarLista("Al inicio", l, "null <-> [10] <-> [20] <-> null", "null <-> [20] <-> [10] <-> null", 2);
        l.insertarEnPosicion(2, 40);   // final (pos == tamanio)
        verificarLista("Al final", l, "null <-> [10] <-> [20] <-> [40] <-> null", "null <-> [40] <-> [20] <-> [10] <-> null", 3);
        l.insertarEnPosicion(2, 30);   // intermedia
        verificarLista("Intermedia", l, "null <-> [10] <-> [20] <-> [30] <-> [40] <-> null", "null <-> [40] <-> [30] <-> [20] <-> [10] <-> null", 4);
        try {
            l.insertarEnPosicion(-1, 5);
            verificar("Posicion -1 lanza excepcion", "excepcion", "no lanzo");
        } catch (IndexOutOfBoundsException e) {
            verificar("Posicion -1 lanza excepcion", "excepcion", "excepcion");
        }
        try {
            l.insertarEnPosicion(5, 5);
            verificar("Posicion > tamanio lanza excepcion", "excepcion", "no lanzo");
        } catch (IndexOutOfBoundsException e) {
            verificar("Posicion > tamanio lanza excepcion", "excepcion", "excepcion");
        }
        verificar("Lista intacta tras errores", "true", String.valueOf(l.verificarEnlaces() && l.getTamanio() == 4));

        titulo("2. eliminarPorValor");
        verificar("Valor inexistente devuelve false", "false", String.valueOf(l.eliminarPorValor(99)));
        verificar("Elimina valor intermedio (20)", "true", String.valueOf(l.eliminarPorValor(20)));
        verificarLista("Tras quitar 20", l, "null <-> [10] <-> [30] <-> [40] <-> null", "null <-> [40] <-> [30] <-> [10] <-> null", 3);
        verificar("Elimina la cabeza (10)", "true", String.valueOf(l.eliminarPorValor(10)));
        verificarLista("Tras quitar 10", l, "null <-> [30] <-> [40] <-> null", "null <-> [40] <-> [30] <-> null", 2);
        verificar("Elimina la cola (40)", "true", String.valueOf(l.eliminarPorValor(40)));
        verificarLista("Tras quitar 40", l, "null <-> [30] <-> null", "null <-> [30] <-> null", 1);
        verificar("Elimina el unico elemento (30)", "true", String.valueOf(l.eliminarPorValor(30)));
        verificarLista("Lista vacia", l, "null <-> null", "null <-> null", 0);
        verificar("Eliminar en lista vacia devuelve false", "false", String.valueOf(l.eliminarPorValor(1)));

        titulo("3. eliminarEnPosicion");
        for (int i = 1; i <= 5; i++) {
            l.insertarFinal(i * 10);   // 10 20 30 40 50
        }
        verificar("Elimina pos 2 -> devuelve 30", "30", String.valueOf(l.eliminarEnPosicion(2)));
        verificarLista("Tras pos 2", l, "null <-> [10] <-> [20] <-> [40] <-> [50] <-> null", "null <-> [50] <-> [40] <-> [20] <-> [10] <-> null", 4);
        verificar("Elimina pos 0 -> devuelve 10", "10", String.valueOf(l.eliminarEnPosicion(0)));
        verificarLista("Tras pos 0", l, "null <-> [20] <-> [40] <-> [50] <-> null", "null <-> [50] <-> [40] <-> [20] <-> null", 3);
        verificar("Elimina ultima pos -> devuelve 50", "50", String.valueOf(l.eliminarEnPosicion(2)));
        verificarLista("Tras ultima pos", l, "null <-> [20] <-> [40] <-> null", "null <-> [40] <-> [20] <-> null", 2);
        try {
            l.eliminarEnPosicion(2);   // pos == tamanio
            verificar("pos == tamanio lanza excepcion", "excepcion", "no lanzo");
        } catch (IndexOutOfBoundsException e) {
            verificar("pos == tamanio lanza excepcion", "excepcion", "excepcion");
        }
        try {
            l.eliminarEnPosicion(-1);
            verificar("pos -1 lanza excepcion", "excepcion", "no lanzo");
        } catch (IndexOutOfBoundsException e) {
            verificar("pos -1 lanza excepcion", "excepcion", "excepcion");
        }
        l.eliminarEnPosicion(0);
        l.eliminarEnPosicion(0);
        verificarLista("Vaciada con eliminarEnPosicion", l, "null <-> null", "null <-> null", 0);
        try {
            l.eliminarEnPosicion(0);
            verificar("Lista vacia lanza excepcion", "excepcion", "no lanzo");
        } catch (IndexOutOfBoundsException e) {
            verificar("Lista vacia lanza excepcion", "excepcion", "excepcion");
        }

        titulo("4. eliminarUltimo");
        verificar("En lista vacia devuelve false", "false", String.valueOf(l.eliminarUltimo()));
        l.insertarFinal(1);
        l.insertarFinal(2);
        l.insertarFinal(3);
        verificar("Elimina ultimo (3)", "true", String.valueOf(l.eliminarUltimo()));
        verificarLista("Tras eliminar ultimo", l, "null <-> [1] <-> [2] <-> null", "null <-> [2] <-> [1] <-> null", 2);
        l.eliminarUltimo();
        verificarLista("Queda un elemento", l, "null <-> [1] <-> null", "null <-> [1] <-> null", 1);
        verificar("Elimina el unico elemento", "true", String.valueOf(l.eliminarUltimo()));
        verificarLista("Lista vacia", l, "null <-> null", "null <-> null", 0);

        titulo("5. insertarOrdenado");
        int[] datos = {50, 10, 30, 20, 40, 30, 5, 60};
        for (int d : datos) {
            l.insertarOrdenado(d);
        }
        verificarLista("Insertando 50,10,30,20,40,30,5,60", l,
                "null <-> [5] <-> [10] <-> [20] <-> [30] <-> [30] <-> [40] <-> [50] <-> [60] <-> null",
                "null <-> [60] <-> [50] <-> [40] <-> [30] <-> [30] <-> [20] <-> [10] <-> [5] <-> null", 8);
        verificar("Cabeza es el minimo (5)", "5", String.valueOf(l.obtener(0)));
        verificar("Cola es el maximo (60)", "60", String.valueOf(l.obtener(7)));

        titulo("6. Metodos de apoyo (buscar, indiceDe, obtener, eliminarPrimero)");
        verificar("buscar(40)", "true", String.valueOf(l.buscar(40)));
        verificar("buscar(99)", "false", String.valueOf(l.buscar(99)));
        verificar("indiceDe(30)", "3", String.valueOf(l.indiceDe(30)));
        verificar("indiceDe(99)", "-1", String.valueOf(l.indiceDe(99)));
        verificar("obtener(5)", "40", String.valueOf(l.obtener(5)));
        verificar("eliminarPrimero()", "true", String.valueOf(l.eliminarPrimero()));
        verificarLista("Tras eliminarPrimero", l,
                "null <-> [10] <-> [20] <-> [30] <-> [30] <-> [40] <-> [50] <-> [60] <-> null",
                "null <-> [60] <-> [50] <-> [40] <-> [30] <-> [30] <-> [20] <-> [10] <-> null", 7);

        System.out.println("\n----------------------------------------");
        System.out.println("Pruebas pasadas: " + pasadas + " | falladas: " + falladas);
        System.out.println("----------------------------------------");
    }

    private static void menu() {
        Scanner teclado = new Scanner(System.in);
        listaDoble lista = new listaDoble();
        int opcion;

        do {
            System.out.println("\n===== LISTA DOBLE =====");
            System.out.println("1. Insertar al inicio");
            System.out.println("2. Insertar al final");
            System.out.println("3. Insertar en posicion");
            System.out.println("4. Insertar ordenado");
            System.out.println("5. Eliminar por valor");
            System.out.println("6. Eliminar en posicion");
            System.out.println("7. Eliminar ultimo");
            System.out.println("8. Mostrar (adelante y atras)");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = teclado.nextInt();

            try {
                switch (opcion) {
                    case 1:
                        System.out.print("Dato: ");
                        lista.insertarInicio(teclado.nextInt());
                        break;
                    case 2:
                        System.out.print("Dato: ");
                        lista.insertarFinal(teclado.nextInt());
                        break;
                    case 3:
                        System.out.print("Posicion: ");
                        int pos = teclado.nextInt();
                        System.out.print("Dato: ");
                        lista.insertarEnPosicion(pos, teclado.nextInt());
                        break;
                    case 4:
                        System.out.print("Dato: ");
                        lista.insertarOrdenado(teclado.nextInt());
                        break;
                    case 5:
                        System.out.print("Valor a eliminar: ");
                        System.out.println(lista.eliminarPorValor(teclado.nextInt())
                                ? "Eliminado" : "No encontrado");
                        break;
                    case 6:
                        System.out.print("Posicion a eliminar: ");
                        System.out.println("Eliminado: " + lista.eliminarEnPosicion(teclado.nextInt()));
                        break;
                    case 7:
                        System.out.println(lista.eliminarUltimo() ? "Ultimo eliminado" : "Lista vacia");
                        break;
                    case 8:
                        System.out.println("Adelante: " + lista.imprimirAdelante());
                        System.out.println("Atras:    " + lista.imprimirAtras());
                        System.out.println("Tamanio:  " + lista.getTamanio());
                        break;
                    case 0:
                        System.out.println("Hasta luego");
                        break;
                    default:
                        System.out.println("Opcion invalida");
                }
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 0);

        teclado.close();
    }

    public static void main(String[] args) {
        bateriaDePruebas();

        // Para usar el menu interactivo, ejecuta con el argumento "menu"
        if (args.length > 0 && args[0].equalsIgnoreCase("menu")) {
            menu();
        }
    }
}

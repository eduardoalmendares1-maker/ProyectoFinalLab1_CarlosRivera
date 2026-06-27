/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinallab1_carlosrivera;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author LENOVO
 */
public class ProyectoFinalLab1_CarlosRivera {

    static Scanner e = new Scanner(System.in);
    static Random random = new Random();
    static final int FILAS = 10;
    static final int COLUMNAS = 10;
    static final char TIERRA = 'X';
    static final char VACIO = ' ';
    static final char PINTADO = '#';
    static char[][] mapa = new char[FILAS][COLUMNAS];
    static boolean[][] visitado = new boolean[FILAS][COLUMNAS];

    public static void main(String[] args) {
        generarMapa();
        menuPrincipal();
    }

    public static void generarMapa() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                if (random.nextInt(100) < 40) {
                    mapa[i][j] = TIERRA;
                } else {
                    mapa[i][j] = VACIO;
                }
            }
        }
    }

    public static void menuPrincipal() {
        mostrarMenu();
        int opcion = e.nextInt();
        switch (opcion) {
            case 1:
                mostrarMapa();
                menuPrincipal();
                break;
            case 2:
                opcionPintarR();
                menuPrincipal();
                break;
            case 3:
                System.out.println("Hasta luego.");
                break;
            default:
                System.out.println("Opcion invalida.");
                menuPrincipal();
                break;

        }
    }

    public static void mostrarMenu() {
        System.out.println("|||MENU|||");
        System.out.println("1. Mostrar Mapa");
        System.out.println("2. Pintar Region");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opcion:");

    }

    public static void mostrarMapa() {
        System.out.print("   ");
        for (int i = 0; i < COLUMNAS; i++) {
            System.out.print(i + "   ");
        }
        System.out.println();
        for (int i = 0; i < FILAS; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < COLUMNAS; j++) {
                System.out.print("[" + mapa[i][j] + "]" + " ");
            }
            System.out.println();
        }
    }

    public static void opcionPintarR() {
        int[] coordenadas = solicitarCoordenada();
        int fila = coordenadas[0];
        int columna = coordenadas[1];
        if (!coordenadaValida(fila, columna)) {
            System.out.println("Coordenadas fuera del mapa.");
            return;
        }
        char caracter = mapa[fila][columna];
        if (caracter == VACIO) {
            System.out.println("No hay region para pintar:");
            return;
        }
        if (caracter == PINTADO) {
            System.out.println("La region ya fue pintada.");
            return;
        }
        limpiarVisitados();
        int cantidad = contarRegion(fila, columna, caracter);
        pintarRegion(fila, columna, caracter);
        System.out.println("Region pintada.");
        System.out.println("Cantidad de celdas: " + cantidad);
        mostrarMapa();
    }

    public static int[] solicitarCoordenada() {
        int[] coordenadas = new int[2];
        System.out.print("Ingrese la fila: ");
        coordenadas[0] = e.nextInt();
        System.out.print("Ingrese la columna: ");
        coordenadas[1] = e.nextInt();
        return coordenadas;
    }

    public static boolean coordenadaValida(int fila, int columna) {
        return (fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS);
    }

    public static void limpiarVisitados() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                visitado[i][j] = false;
            }
        }

    }

    public static int contarRegion(int fila, int columna, char caracter) {
        if (!coordenadaValida(fila, columna)) {
            return 0;
        }
        if (visitado[fila][columna]) {
            return 0;
        }
        if (mapa[fila][columna] != caracter) {
            return 0;
        }
        visitado[fila][columna] = true;
        int cantidad = 1;
        cantidad += contarRegion(fila - 1, columna, caracter);
        cantidad += contarRegion(fila + 1, columna, caracter);
        cantidad += contarRegion(fila, columna - 1, caracter);
        cantidad += contarRegion(fila, columna + 1, caracter);
        return cantidad;
    }

    public static void pintarRegion(int fila, int columna, char caracter) {
        if (!coordenadaValida(fila, columna)) {
            return;
        }
        if (mapa[fila][columna] != caracter) {
            return;
        }
        mapa[fila][columna] = PINTADO;
        pintarRegion(fila - 1, columna, caracter);
        pintarRegion(fila + 1, columna, caracter);
        pintarRegion(fila, columna - 1, caracter);
        pintarRegion(fila, columna + 1, caracter);
    }
}

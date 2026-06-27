/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectofinallab1_carlosrivera;

/**
 *
 * @author LENOVO
 */
public class ProyectoFinalLab1_CarlosRivera {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        generarMapa();
        menuPrincipal();
    }
    public static void generarMapa(){
        
    }
    public static void menuPrincipal(){
        mostarMenu();
        int opcion = tecla.nextInt();
        switch(opcion){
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
    public static void mostrarMenu(){
        System.out.println("|||MENU|||");
        System.out.println("1. Mostrar Mapa");
        System.out.println("2. Pintar Region");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opcion:");
        
    }
    public static void mostrarMapa(){
        System.out.print(" ");
        
    }
    public static void opcionPintarR(){
        
    }
}

    


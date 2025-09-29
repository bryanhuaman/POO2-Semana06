/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana06ejemplo01_adapter;

/**
 *
 * @author PC-DOCENTE-C2A503
 */
public class Semana06Ejemplo01_Adapter {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Cliente conectando un lector SD a un puerto USB 
        //a través del adaptador
        USB dispositivo = new AdaptadorSDaUSB(new LectorTarjetasSD());
        dispositivo.conectarConUSB(); //se traduce la conexión de SD a USB
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package semana06ejemplo01_adapter;

//1. Interfaz requerida por el cliente
//es aquello que todos los demás dispositivos deben cumplir
//el problema a resolver es que interactúe con los elementos/
//dispositivos que no son USB
public interface USB {
    void conectarConUSB();
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package muntanyarusa;

/**
 *
 * @author ellen
 */
 public class Pasajero implements Runnable {
    private final String nombre;
    private final MuntanyaRusa sincronizador;
    
    
    
    public Pasajero(String nombre, MuntanyaRusa sincronizador) {
        this.nombre = nombre;
        this.sincronizador = sincronizador;
    }
    
    private void saludar() {
        System.out.println("Hola el meu nom és : " + nombre);
    }
    
    
    
    private void desembarcar() {
        System.out.println(nombre + " desembarcant");
        System.out.println(nombre + " : A reveure");
    }
    public String getNombre() {
        return nombre;
    }
    
    @Override
    public void run() {
        try {
            
            saludar();
            // Esperamos a que este lleno
            sincronizador.esperarParaEmbarcar();
            //Subimos pasajero
            sincronizador.embarcar(nombre);
            sincronizador.esperarParaDesembarcar();
            desembarcar();
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Pasajero " + nombre + " interrumpido: " + e.getMessage());
        }
    }
    

}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package muntanyarusa;

/**
 *
 * @author ellen
 */
public class Vagon implements Runnable {
    private final MuntanyaRusa sincronizador;
    
    public Vagon(MuntanyaRusa sincronizador) {
        this.sincronizador = sincronizador;
        
    }
    
    @Override
    public void run() {
        try {
            Abierto();
            //Solo cogemos a cuatro pasajeros
            while (sincronizador.getPasajerosRestantes() >= 4) {
                EnViaje();
            }
            
            Cerrar();
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Vagón interrumpido: " + e.getMessage());
            
            
        }
    }
    
    private void Abierto() {
        System.out.println("El vagó està en funcionament  ");
    }
    
    
    
    private void EnViaje() throws InterruptedException {

        sincronizador.iniciarEmbarque();
        sincronizador.esperarVagonLleno();

        int numeroViaje = sincronizador.getViajesRealizados() + 1;
        System.out.println("El vagó està en marxa. Volta : " + numeroViaje + " ........");
        Thread.sleep(1000); //Tiempo de viaje de mentira
        System.out.println("El vagó ha acabat la volta...");
        
        //Esperamos a que todos Desembarquen
        sincronizador.iniciarDesembarque();
        Thread.sleep(500); 
        
        sincronizador.resetearVagon();
    }
    
    private void Cerrar() {
        System.out.println("El vagó acaba");
        //Pasajeros no subidos
        int pasajerosSinViajar = sincronizador.getPasajerosRestantes();
        if (pasajerosSinViajar > 0) {
            for (int i = sincronizador.getTotalPasajeros() - pasajerosSinViajar; 
                 i < sincronizador.getTotalPasajeros(); i++) {
                System.out.println("Pasajero-" + (i + 1) + ": A reveure. Tornaré un altre dia");
            }
        }
        
    }
    
    
}

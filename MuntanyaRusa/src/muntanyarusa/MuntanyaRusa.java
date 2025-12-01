/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package muntanyarusa;

/**
 *
 * @author ellen
 */
import java.util.concurrent.Semaphore;
import java.util.Random;

public class MuntanyaRusa {
    // Semáforos sincronizacion
    private final Semaphore semaforoEmbarcar;
    private final Semaphore semaforoDesembarcar;
    private final Semaphore semaforoVagonLleno;
    private final Semaphore semaforoMutex;
    
    
    private int pasajerosEnVagon;
    private final int TotPasajeros;
    private int viajesRealizados;
    private int pasajerosRestantes;
    
    public MuntanyaRusa(int totalPasajeros) {
        this.semaforoEmbarcar = new Semaphore(0);
        this.semaforoDesembarcar = new Semaphore(0);
        this.semaforoVagonLleno = new Semaphore(0);
        this.semaforoMutex = new Semaphore(1);
        
        this.pasajerosEnVagon = 0;
        this.TotPasajeros = totalPasajeros;
        this.pasajerosRestantes = totalPasajeros;
        this.viajesRealizados = 0;
        
        
    }
    
    public static void main(String[] args) throws InterruptedException {
        Random rand = new Random();
        //Hacemos random entre 10-14
        int totalPasajeros = 10 + rand.nextInt(5); 
        
        System.out.println("A la simulació hi ha " + totalPasajeros + " passatgers");
        
        // Crear el sincronizador 
        MuntanyaRusa sincronizador = new MuntanyaRusa(totalPasajeros);
       
        sincronizador.ejecutarSimulacion();
    }
    
    public void ejecutarSimulacion() throws InterruptedException {
        // Creamos pasajeros
        Thread[] pasajeros = new Thread[TotPasajeros];
        for (int i = 0; i < TotPasajeros; i++) {
            String nombre = obtenerNombrePasajero(i);
            pasajeros[i] = new Thread(new Pasajero(nombre, this));
            pasajeros[i].start();
        }
        
        // VAGON iniciar
        Thread vagon = new Thread(new Vagon(this));
        
        vagon.start();
        
        // ESPERA
        for (int i = 0; i < TotPasajeros; i++) {
            pasajeros[i].join();
        }
        vagon.join();
    }
    
    // METODOS DE SINCRONIZASION PASAJEROS
    public void esperarParaEmbarcar() throws InterruptedException {
        semaforoEmbarcar.acquire();
    }
    
    public void embarcar(String nombre) throws InterruptedException {
        semaforoMutex.acquire();
        pasajerosEnVagon++;
        System.out.println(nombre + " embarcant");
        
        if (pasajerosEnVagon == 4) {
            semaforoVagonLleno.release();
        }
        semaforoMutex.release();
    }
    
    public void esperarParaDesembarcar() throws InterruptedException {
        semaforoDesembarcar.acquire();
    }
    
    // SINCORNIZACION VAGON
    public void iniciarEmbarque() {
        System.out.println("El vago preparat per embarcar...");
        semaforoEmbarcar.release(4);
    }
    
    public void esperarVagonLleno() throws InterruptedException {
        semaforoVagonLleno.acquire();
    }
    
    public void iniciarDesembarque() {
        semaforoDesembarcar.release(4);
    }
    
    public void resetearVagon() throws InterruptedException {
        semaforoMutex.acquire();
        pasajerosEnVagon = 0;
        pasajerosRestantes -= 4;
        viajesRealizados++;
        semaforoMutex.release();
    }
    
    // Getters
    public int getTotalPasajeros() { return TotPasajeros; }
    public int getPasajerosRestantes() { return pasajerosRestantes; }
    public int getViajesRealizados() { return viajesRealizados; }
    
    private String obtenerNombrePasajero(int indice) {
        String[] nombres = {
            "Elena", "Ana", "Jorge", "Antonio", "Pepe", 
            "Noa", "Ricardo", "Valeria", "Marc", "Tomas", "Monica", "Cristobal" ,
            "Alicia", "Valentino", "Felix", "Marta"
        };
        return nombres[indice % nombres.length];
    }
}

package main.java.psp.ud3.ejemplos.ServidorMultiHilo;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.net.Socket;

public class ManejadorCliente implements Runnable {

    private Socket socket;

    public ManejadorCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        String nombreHilo = Thread.currentThread().getName();
        try (Socket conexion = socket) {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(conexion.getInputStream()));
            PrintWriter salida = new PrintWriter(conexion.getOutputStream(), true);
            String mensaje;
            while ((mensaje = entrada.readLine()) != null) {
                System.out.println(nombreHilo + ": " + mensaje);
                if (mensaje.equalsIgnoreCase("FIN")) {
                    salida.println("Conexión finalizada");
                    break;
                }
                salida.println(mensaje.toUpperCase());
            }
        } catch (IOException e) {
            System.out.println("Error de comunicación con " + nombreHilo);
        } finally {
            System.out.println(nombreHilo + " desconectado");
        }
    }
}
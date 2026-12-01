package main.java.psp.ud3.ejemplos.ServidorMultiHilo;

import java.net.ServerSocket;
import java.net.Socket;

public class ServidorMultihilo {

    public static void main(String[] args) throws Exception {
        try (ServerSocket servidor = new ServerSocket(5000)) {
            System.out.println("Servidor multihilo iniciado");
            int contadorClientes = 0;
            while (true) {
                System.out.println("Esperando cliente...");
                Socket socket = servidor.accept();
                contadorClientes++;
                System.out.println("Cliente " + contadorClientes + " conectado");
                ManejadorCliente manejador = new ManejadorCliente(socket);
                Thread hilo = new Thread(manejador, "Cliente-" + contadorClientes);
                hilo.start();
            }
        }
    }
}


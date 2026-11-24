package main.java.psp.ud3.boletin1;

import java.net.ServerSocket;
import java.net.Socket;

public class ej3Servidor {
    public static void main(String[] args) throws Exception {

        ServerSocket servidor = new ServerSocket(6600);
        System.out.println("Esperando cliente...");

        Socket cliente = servidor.accept();

        System.out.println("Cliente conectado");
        System.out.println("IP: " + cliente.getInetAddress());
        System.out.println("Puerto: " + cliente.getPort());
        System.out.println("Puerto local: " + cliente.getLocalPort());


        cliente.close();
        servidor.close();
    }
}
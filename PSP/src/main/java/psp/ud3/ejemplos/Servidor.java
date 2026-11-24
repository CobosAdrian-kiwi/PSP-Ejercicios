package main.java.psp.ud3.ejemplos;

import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) throws Exception {

        ServerSocket servidor = new ServerSocket(5000);
        System.out.println("Esperando cliente...");

        Socket cliente = servidor.accept();

        System.out.println("Cliente conectado");

        cliente.close();
        servidor.close();
    }
}
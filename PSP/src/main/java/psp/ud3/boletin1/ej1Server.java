package main.java.psp.ud3.boletin1;

import java.net.ServerSocket;
import java.net.Socket;

public class ej1Server {
    public static void main(String[] args) throws Exception {

        ServerSocket servidor = new ServerSocket(6000);
        System.out.println("Esperando cliente...");

        Socket cliente = servidor.accept();

        System.out.println("Cliente conectado");

        cliente.close();
        servidor.close();
    }
}

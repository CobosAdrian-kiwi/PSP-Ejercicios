package main.java.psp.ud3.ejemplos;

import java.net.Socket;

public class Cliente {
    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 5000);

        System.out.println("Conectado al servidor");

        socket.close();
    }
}
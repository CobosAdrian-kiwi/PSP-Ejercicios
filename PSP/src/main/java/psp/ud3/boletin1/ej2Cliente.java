package main.java.psp.ud3.boletin1;

import java.net.Socket;

public class ej2Cliente {
    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 6000);

        System.out.println("Conectado al servidor");

        socket.close();
    }
}
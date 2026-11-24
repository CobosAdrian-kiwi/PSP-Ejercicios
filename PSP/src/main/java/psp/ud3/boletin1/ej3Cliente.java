package main.java.psp.ud3.boletin1;

import java.net.Socket;

public class ej3Cliente {
    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("172.19.212.249", 6000);

        System.out.println("Conectado al servidor");

        socket.close();
    }
}
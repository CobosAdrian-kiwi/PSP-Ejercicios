package main.java.psp.ud3.ejemplos.boletin2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente {
    public static void main(String[] args) throws Exception {

        try (Socket socket = new Socket("localhost", 5000)) {

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            salida.println("Ana");

            String respuesta = entrada.readLine();

            System.out.println("Respuesta del servidor: " + respuesta);
        }
    }
}

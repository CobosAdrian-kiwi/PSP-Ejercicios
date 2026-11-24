package main.java.psp.ud3.ejemplos.boletin2;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) throws Exception {

        try (ServerSocket servidor = new ServerSocket(5000)) {
            System.out.println("Esperando cliente...");

            try (Socket socketCliente = servidor.accept()) {
                System.out.println("Cliente conectado");

                BufferedReader entrada = new BufferedReader(new InputStreamReader(socketCliente.getInputStream()));

                PrintWriter salida = new PrintWriter(socketCliente.getOutputStream(), true);

                String nombre = entrada.readLine();
                System.out.println("Nombre recibido: " + nombre);

                salida.println("Hola " + nombre + ", bienvenido al servidor");
            }
        }

        System.out.println("Servidor finalizado");
    }
}

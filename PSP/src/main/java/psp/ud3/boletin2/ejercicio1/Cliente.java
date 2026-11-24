package main.java.psp.ud3.boletin2.ejercicio1;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        try (Socket socket = new Socket("localhost", 5000)) {

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            System.out.println("Introduce tu nombre...");
            String nombre = sc.nextLine();
            System.out.println("Introduce tu edad...");
            int edad = sc.nextInt();

            salida.println(nombre);
            salida.println(edad);

            String respuesta = entrada.readLine();

            System.out.println("Respuesta del servidor: " + respuesta);
        }
    }
}

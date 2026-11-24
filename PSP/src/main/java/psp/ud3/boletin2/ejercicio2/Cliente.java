package main.java.psp.ud3.boletin2.ejercicio2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Socket socket = new Socket("localhost", 1611)){

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            System.out.println("Introduce el primer numero: ");
            int num1 = sc.nextInt();
            sc.nextLine(); // <-- ESTO es lo que limpia el "Enter"

            System.out.println("Introduce la operacion a ejecutar (+,-,*,/)");
            String op = sc.nextLine();

            System.out.println("Introduce el segundo numero: ");
            int num2 = sc.nextInt();
            sc.nextLine(); // <-- Conviene ponerlo también aquí por si lees más texto después

            salida.println(num1);
            salida.println(op);
            salida.println(num2);

            String respuestaServer = entrada.readLine();

            System.out.println(respuestaServer);


        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

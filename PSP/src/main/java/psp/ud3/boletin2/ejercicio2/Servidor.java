package main.java.psp.ud3.boletin2.ejercicio2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {

        try(ServerSocket servidor = new ServerSocket(1611)){
            System.out.println("Esperando cliente...");

            try (Socket cliente = servidor.accept()){

                BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));

                PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);

                int resultado;
                int num1 = Integer.parseInt(entrada.readLine());
                String operacion = entrada.readLine();
                int num2 = Integer.parseInt(entrada.readLine());

                System.out.println("DATOS RECIBIDOS: \n" +
                        num1 + " " + operacion + " " + num2);

                switch (operacion){
                    case "+":
                        resultado = num1 + num2;
                        salida.println(resultado);
                        break;
                    case "-":
                        resultado = num1 - num2;
                        salida.println(resultado);
                        break;
                    case "*":
                        resultado = num1 * num2;
                        salida.println(resultado);
                        break;
                    case "/":
                        try {
                            resultado = num1 / num2;
                            salida.println(resultado);
                        } catch (ArithmeticException e) {
                            String error = "No se puede dividir entre 0";
                            salida.println(error);
                        }
                        break;
                    default:
                        salida.println("No se introdujo una operacion válida");
                        break;
                }

                cliente.close();
                servidor.close();

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

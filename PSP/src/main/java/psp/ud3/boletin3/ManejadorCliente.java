package main.java.psp.ud3.boletin3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ManejadorCliente implements Runnable {

    private int numCliente;

    private Socket socket;

    public ManejadorCliente(Socket socket, int numCliente) {
        this.socket = socket; this.numCliente = numCliente;
    }

    @Override
    public void run() {
        String nombreHilo = Thread.currentThread().getName();
        try (Socket conexion = socket) {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(conexion.getInputStream()));
            PrintWriter salida = new PrintWriter(conexion.getOutputStream(), true);
            String mensaje;

            while ((mensaje = entrada.readLine()) != null) {

                String[] partes = mensaje.split(" ");
                String respuesta = "";

                switch (partes[0].toUpperCase()){
                    case "HOLA":
                        System.out.println("Cliente"+numCliente+"- HOLA");
                        respuesta = "Hola usuario/a";
                        salida.println(respuesta);
                        break;
                    case "SUMA":
                        if (partes[1] != null && partes[2] != null){
                            System.out.println("Cliente"+numCliente+"- SUMA "+ partes[1] + partes[2]);

                            int result = Integer.parseInt(partes[1]) + Integer.parseInt(partes[2]);

                            respuesta = String.valueOf(result);
                            salida.println(respuesta);
                        }else {
                            respuesta = "No hay 2 datos que se puedan sumar";
                            salida.println(respuesta);
                        }
                        break;
                    case "MAYUS":
                        System.out.println("Cliente"+numCliente+"- "+ mensaje);
                        StringBuilder sb = new StringBuilder();
                        for (int i = 1; i < partes.length; i++){
                            if (partes[i] != null) {
                                sb.append(partes[i].toUpperCase());
                                sb.append(" ");
                            }
                        }

                        respuesta = sb.toString();
                        salida.println(respuesta);
                        break;
                    case "FIN":
                        System.out.println("Cliente"+numCliente+"- FIN");
                        break;
                    default:
                        System.out.println("Cliente"+numCliente+"- DESCONOCIDO");
                        salida.println("Comando desconocido");
                        break;

                }

            }
        } catch (IOException e) {
            System.out.println("Error de comunicación con " + nombreHilo);
        } finally {
            System.out.println("Cliente"+numCliente+"- desconectado...");
        }
    }
}
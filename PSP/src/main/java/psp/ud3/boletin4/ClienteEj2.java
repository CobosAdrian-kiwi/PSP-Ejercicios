package main.java.psp.ud3.boletin4;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.sql.SQLOutput;
import java.util.Scanner;

public class ClienteEj2 {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        try (DatagramSocket socket = new DatagramSocket()) {

            String operacion = null;

            while (!operacion.equalsIgnoreCase("FIN")) {
                System.out.println("Introduce una operacion (SUMA/RESTA/MULTI/DIVI/FIN");
                operacion = sc.nextLine();

                if (!operacion.equalsIgnoreCase("FIN")) {

                    System.out.println("Introduce el primer numero");
                    int num1 = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Introduce el segundo numero");
                    int num2 = sc.nextInt();
                    sc.nextLine();

                    String mensaje = operacion +";"+num1+";"+num2;

                    byte[] datos = mensaje.getBytes(StandardCharsets.UTF_8);
                    InetAddress direccion = InetAddress.getByName("localhost");
                    DatagramPacket paquete = new DatagramPacket(datos, datos.length, direccion, 5000);
                    socket.send(paquete);

                    // Recibir mensaje
                    byte[] buffer = new byte[1024];
                    DatagramPacket paqueteRespuesta = new DatagramPacket(buffer, buffer.length);
                    socket.receive(paqueteRespuesta);
                    String respuesta = new String(paqueteRespuesta.getData(), paqueteRespuesta.getOffset(), paqueteRespuesta.getLength(), StandardCharsets.UTF_8);
                    System.out.println("Servidor: " + respuesta);
                }
            }
        }
    }
}
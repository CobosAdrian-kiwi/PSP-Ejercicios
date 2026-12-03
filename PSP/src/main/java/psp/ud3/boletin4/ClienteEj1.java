package main.java.psp.ud3.boletin4;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClienteEj1 {

    public static void main(String[] args) throws Exception {

        Scanner sc  = new Scanner(System.in);

        try (DatagramSocket socket = new DatagramSocket()) {

            //Enviar mensaje

            System.out.println("Introduce el mensaje a cambiar a mayusculas");
            String mensaje = sc.nextLine();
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
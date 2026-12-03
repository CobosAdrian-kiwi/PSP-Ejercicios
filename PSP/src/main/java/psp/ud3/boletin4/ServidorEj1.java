package main.java.psp.ud3.boletin4;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

public class ServidorEj1 {

    public static void main(String[] args) throws Exception {

        try (DatagramSocket socket = new DatagramSocket(5000)) {

            System.out.println("Servidor UDP iniciado");
            System.out.println("Esperando mensaje...");

            //Recibir mensaje
            byte[] buffer = new byte[1024];
            DatagramPacket paquete = new DatagramPacket(buffer, buffer.length);
            socket.receive(paquete);
            String mensaje = new String(paquete.getData(), paquete.getOffset(), paquete.getLength(), StandardCharsets.UTF_8);

            System.out.println("Mensaje recibido: " + mensaje);

            System.out.println("IP cliente: " + paquete.getAddress());
            System.out.println("Puerto cliente: " + paquete.getPort());

            // Enviar respuesta
            String respuesta = "Mensaje recibido correctamente";
            byte[] datosRespuesta = respuesta.getBytes(StandardCharsets.UTF_8);
            DatagramPacket paqueteRespuesta = new DatagramPacket(datosRespuesta, datosRespuesta.length, paquete.getAddress(), paquete.getPort());
            socket.send(paqueteRespuesta);
        }
    }
}
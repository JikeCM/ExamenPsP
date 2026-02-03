package de.etg.psp.examen.servidor;

import java.net.ServerSocket;
import java.net.Socket;

import static de.etg.psp.examen.common.Constantes.PUERTO;

public class Servidor {

    public static void main(String[] args) {

        try (ServerSocket server = new ServerSocket(PUERTO)) {
            while (true) {
                Socket cliente = server.accept();
                new Thread(new Calculadora(cliente)).start();
            }
        } catch (Exception e) {
        }
    }
}

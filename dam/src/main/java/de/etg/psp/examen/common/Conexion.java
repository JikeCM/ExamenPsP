package de.etg.psp.examen.common;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class Conexion {

    public static String leer(Socket cliente) throws IOException {
        BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
        return entrada.readLine();
    }

    public static void escribir(Socket cliente, String mensaje) throws IOException {
        BufferedWriter salida = new BufferedWriter(new OutputStreamWriter(cliente.getOutputStream()));
        salida.write(mensaje);
        salida.flush();
    }
}

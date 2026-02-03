package de.etg.psp.examen.cliente;

import java.io.IOException;
import java.net.Socket;

import static de.etg.psp.examen.common.Constantes.HOST;
import static de.etg.psp.examen.common.Constantes.PUERTO;

public class Cliente {
    public static void main(String[] args) throws IOException{
        Socket cliente = new Socket(HOST,PUERTO);
        
        cliente.close();
    }
}
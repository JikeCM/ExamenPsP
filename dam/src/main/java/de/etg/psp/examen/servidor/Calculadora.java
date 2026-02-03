package de.etg.psp.examen.servidor;

import java.io.IOException;
import java.net.Socket;

import de.etg.psp.examen.common.Conexion;
import static de.etg.psp.examen.common.Constantes.COMPLEJA;
import static de.etg.psp.examen.common.Constantes.SENCILLA;
import static de.etg.psp.examen.common.Constantes.SEPARADOR;
import static de.etg.psp.examen.common.Constantes.TIPO_OPERACION;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Calculadora implements Runnable {

    private Socket cliente;

    @Override
    public void run() {
        Operaciones operacion = new Operaciones();
        try {
            String[] msg_calculo = Conexion.leer(cliente).trim().split(SEPARADOR);
            if (msg_calculo[TIPO_OPERACION].equals(SENCILLA)) {
                Conexion.escribir(cliente, operacion.operacionSencilla(msg_calculo));
                cliente.close();
            }
            if (msg_calculo[TIPO_OPERACION].equals(COMPLEJA)) {
                Conexion.escribir(cliente, operacion.operacionSencilla(msg_calculo));
                cliente.close();
            }

        } catch (IOException ioe) {
            throw new RuntimeException(ioe.getMessage());
        }
    }

}

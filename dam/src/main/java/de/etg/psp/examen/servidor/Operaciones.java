package de.etg.psp.examen.servidor;

import static de.etg.psp.examen.common.Constantes.DIVISION;
import static de.etg.psp.examen.common.Constantes.HISTORIAL;
import static de.etg.psp.examen.common.Constantes.MAS;
import static de.etg.psp.examen.common.Constantes.MENOS;
import static de.etg.psp.examen.common.Constantes.MULTIPLICACION;
import static de.etg.psp.examen.common.Constantes.NUM_DOS;
import static de.etg.psp.examen.common.Constantes.NUM_UNO;
import static de.etg.psp.examen.common.Constantes.OPERADOR;

public class Operaciones {

    private int n1;
    private int n2;
    private int n3;
    private int n4;
    private int n5;
    private int solucion;
    private int s;
    private int c;

    public String operacionSencilla(String[] msg_calculo) {
        switch (msg_calculo[OPERADOR]) {
            case MAS:
                n1 = Integer.parseInt(msg_calculo[NUM_UNO]);
                n2 = Integer.parseInt(msg_calculo[NUM_DOS]);
                solucion = n1 + n2;
                s++;
                break;
            case MENOS:
                n1 = Integer.parseInt(msg_calculo[NUM_UNO]);
                n2 = Integer.parseInt(msg_calculo[NUM_DOS]);
                solucion = n1 - n2;
                s++;
                break;
            case MULTIPLICACION:
                n1 = Integer.parseInt(msg_calculo[NUM_UNO]);
                n2 = Integer.parseInt(msg_calculo[NUM_DOS]);
                solucion = n1 * n2;
                s++;
                break;
            case DIVISION:
                n1 = Integer.parseInt(msg_calculo[NUM_UNO]);
                n2 = Integer.parseInt(msg_calculo[NUM_DOS]);
                solucion = n1 / n2;
                s++;
                break;
            default:
                throw new AssertionError();
        }
        return HISTORIAL.formatted(msg_calculo[NUM_UNO], msg_calculo[OPERADOR], msg_calculo[NUM_DOS], solucion, s, c);
    }

    public String operacionCompleja(String[] msg_calculo) {
        switch (msg_calculo[OPERADOR]) {
            case MAS:
                n1 = Integer.parseInt(msg_calculo[NUM_UNO]);
                n2 = Integer.parseInt(msg_calculo[NUM_DOS]);
                solucion = n1 + n2;
                c++;
                break;
            case MENOS:
                n1 = Integer.parseInt(msg_calculo[NUM_UNO]);
                n2 = Integer.parseInt(msg_calculo[NUM_DOS]);
                solucion = n1 - n2;
                c++;
                break;
            case MULTIPLICACION:
                n1 = Integer.parseInt(msg_calculo[NUM_UNO]);
                n2 = Integer.parseInt(msg_calculo[NUM_DOS]);
                solucion = n1 * n2;
                c++;
                break;
            case DIVISION:
                n1 = Integer.parseInt(msg_calculo[NUM_UNO]);
                n2 = Integer.parseInt(msg_calculo[NUM_DOS]);
                solucion = n1 / n2;
                c++;
                break;
            default:
                throw new AssertionError();
        }
        return HISTORIAL.formatted(msg_calculo[NUM_UNO], msg_calculo[OPERADOR], msg_calculo[NUM_DOS], solucion, s, c);
    }

}

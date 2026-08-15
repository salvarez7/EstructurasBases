package org.example.Model;

import org.apache.commons.collections4.Bag;

import java.util.Objects;
import java.util.Stack;

public class Paciente {
    private String cc;
    private int preferenciaRacion;
    private String recetaMedica;
    private int intentosRestantes = 3;


    public Paciente(String cc, int preferenciaRacion, String recetaMedica, int intentosRestantes) {
        this.cc = cc;
        this.preferenciaRacion = preferenciaRacion;
        this.recetaMedica = recetaMedica;
        this.intentosRestantes = intentosRestantes;
    }


    public String getCc() {
        return cc;
    }

    public int getPreferenciaRacion() {
        return preferenciaRacion;
    }

    public String getRecetaMedica() {
        return recetaMedica;
    }

    public int getIntentosRestantes() {
        return intentosRestantes;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Paciente paciente)) return false;
        return preferenciaRacion == paciente.preferenciaRacion && intentosRestantes == paciente.intentosRestantes && Objects.equals(cc, paciente.cc) && Objects.equals(recetaMedica, paciente.recetaMedica);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cc, preferenciaRacion, recetaMedica, intentosRestantes);
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "cc='" + cc + '\'' +
                ", preferenciaRacion=" + preferenciaRacion +
                ", recetaMedica='" + recetaMedica + '\'' +
                ", intentosRestantes=" + intentosRestantes +
                '}';
    }

    public static boolean confirmarMedicamentos(String recetaMedica, Bag medicamentos) {
        try {
            boolean salida = false ;
            int a = 0;
            int b = 0;
            int c = 0;


            for (int i = 0; i < recetaMedica.length(); i++) {
                char med = recetaMedica.charAt(i);

                if (med == 'A') {
                    a++;
                } else if (med == 'B') {
                    b++;
                } else if (med == 'C') {
                    c++;
                }
            }
            if (medicamentos.getCount("A") >= a &&
                    medicamentos.getCount("B") >= b &&
                    medicamentos.getCount("C") >= c){
                salida = true;}
            return salida;

        } catch (Exception e) {
            return false;
        }
    }

    public static String removerMedicamentos(String recetaMedica, Bag medicamentos) {
        if (recetaMedica == null || medicamentos == null) {
            return "ERROR";
        }

        try {
            String salida = "";
            int a = 0;
            int b = 0;
            int c = 0;


            for (int i = 0; i < recetaMedica.length(); i++) {
                char med = recetaMedica.charAt(i);

                if (med == 'A') {
                    a++;
                } else if (med == 'B') {
                    b++;
                } else if (med == 'C') {
                    c++;
                }
            }

           medicamentos.remove("A", a);
           medicamentos.remove("B", b);
           medicamentos.remove("C", c);

           salida = "Se han removido: " + a + " A, " + b +  " B y " + c + " C.";

            return salida;

        } catch (Exception e) {
            return "ERROR";
        }
    }
    public static boolean confirmarRaciones(Stack<Integer> raciones, int preferenciaRacion ) {
        try {
            boolean salida = false;

            if (raciones.peek() == preferenciaRacion){
                salida  = true;
            }
            return salida;

        } catch (Exception e) {
            return false;
        }
    }

    public static String removerRaciones(Stack<Integer> raciones ) {
        try {
            String salida = "Se ha removido la racion " + raciones.pop();

            return salida;

        } catch (Exception e) {
            return "ERROR";
        }
    }
}


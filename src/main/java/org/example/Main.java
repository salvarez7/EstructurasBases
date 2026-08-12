package org.example;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Stack<Integer> raciones = new Stack<>();
        Queue<Integer> fila = new LinkedList<>();

        raciones.push(1);
        raciones.push(1);
        raciones.push(0);
        raciones.push(0);
        raciones.push(0);
        raciones.push(1);
//            raciones.push(1);


        fila.add(1);
        fila.add(1);
        fila.add(1);
        fila.add(0);
        fila.add(0);
        fila.add(1);
//            fila.add(0);

        System.out.println(SistemaAsistencia(raciones, fila));
    }




    public static  String SistemaAsistencia (Stack<Integer> raciones, Queue<Integer> fila) {
        try {
            String devolver= "";
            String bloqueo = "";
            int comieron = 0;
            int contadorSinComer = 0;


            while (!fila.isEmpty()) {

                if (fila.peek() == raciones.peek()) {
                    comieron++;
                    contadorSinComer = 0;
                    raciones.pop();
                    fila.poll();
                } else {
                    contadorSinComer++;
                    fila.add(fila.poll());
                    if (contadorSinComer == fila.size()) {
                        bloqueo = "Bloqueo Logistico: ";

                        break;
                    }
                }

            }
            devolver = bloqueo + "" + comieron + " Refugiados comieron, " + contadorSinComer + " No lograron comer";

            return devolver;

        } catch (Exception e) {
            return "Error";
        }


    }
}

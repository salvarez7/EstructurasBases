package org.example;

import org.example.Model.Campamento;
import org.example.Model.Paciente;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        try {
            File rutaArchivo = new File("src/main/resources/pacientes.txt");
            FileReader archivoLectura = new FileReader(rutaArchivo);
            BufferedReader datosArchivos = new BufferedReader(archivoLectura);

            String dato;
            String[] datoSeparado;

            Campamento campamento1 = new Campamento();
            Campamento campamento2 = new Campamento();
            Campamento campamento3 = new Campamento();

            campamento1.aprovisionar();


            while ((dato = datosArchivos.readLine()) != null) {
                datoSeparado = dato.split(";");

                if (datoSeparado.length != 4) continue;

                String cc = datoSeparado[0];
                int racion = Integer.parseInt(datoSeparado[1]);
                String medincamentosNecesitados = datoSeparado[2];
                int vidas = Integer.parseInt(datoSeparado[3]);

                Paciente paciente = new Paciente(cc, racion, medincamentosNecesitados, vidas);
                campamento1.agregarPaciente(paciente);
            }

            while (!campamento1.getFila().isEmpty()){
            Paciente pacienteActual = campamento1.obtenerPrimero();

                if (Paciente.confirmarMedicamentos(pacienteActual.getRecetaMedica(), campamento1.getMedicamentos()) &&
                        Paciente.confirmarRaciones(campamento1.getRaciones(), pacienteActual.getPreferenciaRacion())) {


                    Paciente.removerMedicamentos(pacienteActual.getRecetaMedica(), campamento1.getMedicamentos());
                    Paciente.removerRaciones(campamento1.getRaciones());

                    // Sacamos al paciente atendido de la estructura de campamento
                    campamento1.quitarPaciente(pacienteActual);

                    System.out.println("Paciente " + pacienteActual.getCc() + " sanado");

                } else if (Paciente.confirmarMedicamentos(pacienteActual.getRecetaMedica(), campamento1.getMedicamentos())
                        && !Paciente.confirmarRaciones(campamento1.getRaciones(), pacienteActual.getPreferenciaRacion())) {

                    // 1. Se remueve de la posición actual (frente/tope)
                    Paciente pacienteMover = campamento1.quitarPaciente();

                    // 2. Se reinserta al final de la cola
                    campamento1.agregarPaciente(pacienteMover);

                    System.out.println("Paciente " + pacienteMover.getCc() + " tiene medicinas pero no su ración. Pasa al final de la cola.");
                }





            }



        } catch (IOException io) {
            throw new RuntimeException(io);
        }
    }
}

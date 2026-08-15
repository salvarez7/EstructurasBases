package org.example.Model;

import org.apache.commons.collections4.Bag;
import org.apache.commons.collections4.bag.HashBag;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.*;


public class Campamento {

    private Stack<Integer> raciones = new Stack<>();
    private Queue<Paciente> fila = new LinkedList<>();
    private Bag<String> medicamentos = new HashBag<>();

    public Campamento(Stack<Integer> raciones, Queue<Paciente> fila, Bag<String> medicamentos) {
        this.raciones = raciones;
        this.fila = fila;
        this.medicamentos = medicamentos;
    }

    public Campamento() {

    }

    public Stack<Integer> getRaciones() {
        return raciones;
    }

    public Queue<Paciente> getFila() {
        return fila;
    }

    public Bag<String> getMedicamentos() {
        return medicamentos;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Campamento that)) return false;
        return Objects.equals(raciones, that.raciones) && Objects.equals(fila, that.fila) && Objects.equals(medicamentos, that.medicamentos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(raciones, fila, medicamentos);
    }

    @Override
    public String toString() {
        return "Campamento{" +
                "raciones=" + raciones +
                ", fila=" + fila +
                ", medicamentos=" + medicamentos +
                '}';
    }

    public void aprovisionar() {
        Random random = new Random();

        for (int i = 0; i < 30; i++) {
            int racion = random.nextInt(2);
            raciones.push(racion);
        }

        for (int i = 0; i < 500; i++) {
            int numero = random.nextInt(3);

            if (numero == 0) {
                medicamentos.add("A");
            } else if (numero == 1) {
                medicamentos.add("B");
            } else {
                medicamentos.add("C");
            }
        }
    }

    public void agregarPaciente(Paciente paciente) {
        fila.add(paciente);
    }

    public void quitarPaciente (Paciente paciente){
        fila.poll();
    }

    public Paciente obtenerPrimero() {
        if (!fila.isEmpty()) {
            return fila.peek();
        }
        return null;
    }
}

package net.salesianos.investigador.quimico;

import net.salesianos.investigador.Investigador;
import net.salesianos.trabajodual.TrabajoDual;
import java.util.ArrayList;

public class Quimico extends Investigador implements TrabajoDual {

    private ArrayList<String> elementos;

    public Quimico(String nombre, String especialidad, double sueldo) {
        super(nombre, especialidad, sueldo);
        this.elementos = new ArrayList<>();
    }

    public ArrayList<String> getElementos() {
        return elementos;
    }

    public void añadirElemento(String elem) {
        elementos.add(elem);
        System.out.println("Elemento '" + elem + "' añadido a la formula");
    }

    @Override
    public String estadoSueldo() {
        if (getSueldo() < 1200) {
            return "Aviso: el sueldo de " + getNombre() + " es " + getSueldo() + " euros, hay que pedir aumento";
        }
        return "El sueldo de " + getNombre() + " es correcto (" + getSueldo() + " euros)";
    }

    @Override
    public void trabajar() {
        if (elementos.isEmpty()) {
            throw new IllegalStateException("No hay elementos en la reaccion");
        }
        int n = elementos.size();
        for (int i = 0; i < n / 2; i++) {
            String aux = elementos.get(i);
            elementos.set(i, elementos.get(n - 1 - i));
            elementos.set(n - 1 - i, aux);
        }
        System.out.println("Elementos mezclados: " + elementos);
    }

    @Override
    public void trabajoDual() {
        if (elementos.isEmpty()) {
            throw new IllegalStateException("No hay elementos en la reaccion");
        }
        for (int i = 0; i < elementos.size() - 1; i++) {
            for (int j = 0; j < elementos.size() - 1 - i; j++) {
                if (elementos.get(j).length() > elementos.get(j + 1).length()) {
                    String aux = elementos.get(j);
                    elementos.set(j, elementos.get(j + 1));
                    elementos.set(j + 1, aux);
                }
            }
        }
        System.out.println("Ordenados por longitud");
        String eliminado = elementos.remove(elementos.size() - 1);
        System.out.println("Eliminado el mas largo: " + eliminado);
        System.out.println("Lista ahora: " + elementos);
    }
}

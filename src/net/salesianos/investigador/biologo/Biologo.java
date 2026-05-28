package net.salesianos.investigador.biologo;

import net.salesianos.investigador.Investigador;
import net.salesianos.trabajodual.TrabajoDual;
import java.util.ArrayList;

public class Biologo extends Investigador implements TrabajoDual {

    private ArrayList<String> especimenes;

    public Biologo(String nombre, String especialidad, double sueldo) {
        super(nombre, especialidad, sueldo);
        this.especimenes = new ArrayList<>();
    }

    public ArrayList<String> getEspecimenes() {
        return especimenes;
    }

    public void añadirEspecimen(String e) {
        especimenes.add(e);
        System.out.println("Especimen '" + e + "' añadido");
    }

    @Override
    public String estadoSueldo() {
        if (getSueldo() < 1500) {
            return "Aviso: el sueldo de " + getNombre() + " es " + getSueldo() + " euros, hay que pedir aumento";
        }
        return "El sueldo de " + getNombre() + " es correcto (" + getSueldo() + " euros)";
    }

    @Override
    public void trabajar() {
        if (especimenes.isEmpty()) {
            throw new IllegalStateException("No hay especimenes en la lista");
        }
        for (int i = 0; i < especimenes.size() - 1; i++) {
            for (int j = 0; j < especimenes.size() - 1 - i; j++) {
                if (especimenes.get(j).length() > especimenes.get(j + 1).length()) {
                    String aux = especimenes.get(j);
                    especimenes.set(j, especimenes.get(j + 1));
                    especimenes.set(j + 1, aux);
                }
            }
        }
        System.out.println("Lista ordenada por longitud");
        String eliminado = especimenes.remove(especimenes.size() - 1);
        System.out.println("Eliminado el mas largo: " + eliminado);
        System.out.println("Lista ahora: " + especimenes);
    }

    @Override
    public void trabajoDual() {
        if (especimenes.isEmpty()) {
            throw new IllegalStateException("No hay especimenes en la lista");
        }
        int n = especimenes.size();
        for (int i = 0; i < n / 2; i++) {
            String aux = especimenes.get(i);
            especimenes.set(i, especimenes.get(n - 1 - i));
            especimenes.set(n - 1 - i, aux);
        }
        System.out.println("Lista invertida (trabajo dual): " + especimenes);
    }
}

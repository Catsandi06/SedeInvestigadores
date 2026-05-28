package net.salesianos.investigador.matematico;

import net.salesianos.investigador.Investigador;

public class Matematico extends Investigador {

    private int[][] matriz;

    public Matematico(String nombre, String especialidad, double sueldo) {
        super(nombre, especialidad, sueldo);
        this.matriz = new int[3][3];
    }

    public int[][] getMatriz() {
        return matriz;
    }

    public void setMatriz(int[][] matriz) {
        if (matriz.length != 3 || matriz[0].length != 3) {
            throw new IllegalArgumentException("La matriz tiene que ser 3x3");
        }
        this.matriz = matriz;
    }

    @Override
    public String estadoSueldo() {
        if (getSueldo() < 1800) {
            return "Aviso: el sueldo de " + getNombre() + " es " + getSueldo() + " euros, hay que pedir aumento";
        }
        return "El sueldo de " + getNombre() + " es correcto (" + getSueldo() + " euros)";
    }

    @Override
    public void trabajar() {
        System.out.println("Elige si quieres multiplicar o sumar desde el menu");
        mostrarMatriz();
    }

    public void trabajar(int n) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = matriz[i][j] * n;
            }
        }
        System.out.println("Multiplicado por " + n + ":");
        mostrarMatriz();
    }

    public void trabajar(int[][] otraMatriz) {
        if (otraMatriz.length != 3 || otraMatriz[0].length != 3) {
            throw new IllegalArgumentException("La otra matriz tambien tiene que ser 3x3");
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = matriz[i][j] + otraMatriz[i][j];
            }
        }
        System.out.println("Resultado de sumar las dos matrices:");
        mostrarMatriz();
    }

    public void mostrarMatriz() {
        System.out.println("Matriz actual:");
        for (int i = 0; i < 3; i++) {
            System.out.print("[ ");
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println("]");
        }
    }
}

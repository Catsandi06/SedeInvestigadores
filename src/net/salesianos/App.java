package net.salesianos;

import java.util.Scanner;
import net.salesianos.investigador.Investigador;
import net.salesianos.investigador.matematico.Matematico;
import net.salesianos.investigador.biologo.Biologo;
import net.salesianos.investigador.quimico.Quimico;
import net.salesianos.gestorficheros.GestorFicheros;

public class App {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== SEDE DE INVESTIGADORES ===");
        seleccionarInvestigador();
        sc.close();
    }

    public static void seleccionarInvestigador() {
        System.out.println("\nElige tipo de investigador:");
        System.out.println("1 - Matematico");
        System.out.println("2 - Biologo");
        System.out.println("3 - Quimico");
        System.out.println("4 - Ver todos los registrados");
        System.out.print("Opcion: ");

        int op = -1;
        try {
            op = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: tienes que escribir un numero");
            return;
        } finally {
            System.out.println("Seleccion procesada");
        }

        if (op == 1) {
            menuMatematico();
        } else if (op == 2) {
            menuBiologo();
        } else if (op == 3) {
            menuQuimico();
        } else if (op == 4) {
            GestorFicheros.mostrarDatos();
            seleccionarInvestigador();
        } else {
            System.out.println("Opcion no valida");
        }
    }

    public static void menuMatematico() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Especialidad: ");
        String esp = sc.nextLine();
        double sueldo = leerSueldo();

        Matematico mat = new Matematico(nombre, esp, sueldo);
        GestorFicheros.guardarDatos("MATEMATICO|" + nombre + "|" + esp + "|" + sueldo);

        int opcion = 0;
        while (opcion != 7) {
            System.out.println("\nMenu Matematico:");
            System.out.println("1 - Ver datos");
            System.out.println("2 - Calculo basico");
            System.out.println("3 - Estado sueldo");
            System.out.println("4 - Multiplicar matriz por numero");
            System.out.println("5 - Sumar otra matriz");
            System.out.println("6 - Ver matriz actual");
            System.out.println("7 - Salir");
            System.out.print(">> ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());

                if (opcion == 1) {
                    mat.identificacion();
                } else if (opcion == 2) {
                    calcularBasico(mat);
                } else if (opcion == 3) {
                    System.out.println(mat.estadoSueldo());
                } else if (opcion == 4) {
                    System.out.print("Numero por el que multiplicar: ");
                    try {
                        int n = Integer.parseInt(sc.nextLine().trim());
                        mat.trabajar(n);
                    } catch (NumberFormatException e) {
                        System.out.println("Eso no es un numero entero");
                    } finally {
                        System.out.println("Fin de la multiplicacion");
                    }
                } else if (opcion == 5) {
                    pedirYSumarMatriz(mat);
                } else if (opcion == 6) {
                    mat.mostrarMatriz();
                } else if (opcion != 7) {
                    System.out.println("Opcion incorrecta");
                }

            } catch (NumberFormatException e) {
                System.out.println("Pon un numero");
                opcion = 0;
            } finally {
                System.out.println("");
            }
        }
    }

    public static void pedirYSumarMatriz(Matematico mat) {
        System.out.println("Introduce la segunda matriz 3x3:");
        int[][] m = new int[3][3];
        try {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print("[" + i + "][" + j + "]: ");
                    m[i][j] = Integer.parseInt(sc.nextLine().trim());
                }
            }
            mat.trabajar(m);
        } catch (NumberFormatException e) {
            System.out.println("Valor no valido, cancelando operacion");
        } finally {
            System.out.println("Fin de la suma matricial");
        }
    }

    public static void menuBiologo() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Especialidad: ");
        String esp = sc.nextLine();
        double sueldo = leerSueldo();

        Biologo bio = new Biologo(nombre, esp, sueldo);
        GestorFicheros.guardarDatos("BIOLOGO|" + nombre + "|" + esp + "|" + sueldo);

        int opcion = 0;
        while (opcion != 8) {
            System.out.println("\nMenu Biologo:");
            System.out.println("1 - Ver datos");
            System.out.println("2 - Calculo basico");
            System.out.println("3 - Estado sueldo");
            System.out.println("4 - Añadir especimen");
            System.out.println("5 - Trabajar (ordenar y eliminar mayor)");
            System.out.println("6 - Trabajo dual (invertir lista)");
            System.out.println("7 - Ver especimenes");
            System.out.println("8 - Salir");
            System.out.print(">> ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());

                if (opcion == 1) {
                    bio.identificacion();
                } else if (opcion == 2) {
                    calcularBasico(bio);
                } else if (opcion == 3) {
                    System.out.println(bio.estadoSueldo());
                } else if (opcion == 4) {
                    System.out.print("Nombre del especimen: ");
                    bio.añadirEspecimen(sc.nextLine());
                } else if (opcion == 5) {
                    try {
                        bio.trabajar();
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    } finally {
                        System.out.println("Trabajo terminado");
                    }
                } else if (opcion == 6) {
                    try {
                        bio.trabajoDual();
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    } finally {
                        System.out.println("Trabajo dual terminado");
                    }
                } else if (opcion == 7) {
                    System.out.println("Especimenes: " + bio.getEspecimenes());
                } else if (opcion != 8) {
                    System.out.println("Opcion incorrecta");
                }

            } catch (NumberFormatException e) {
                System.out.println("Pon un numero");
                opcion = 0;
            } finally {
                System.out.println("");
            }
        }
    }

    public static void menuQuimico() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Especialidad: ");
        String esp = sc.nextLine();
        double sueldo = leerSueldo();

        Quimico qui = new Quimico(nombre, esp, sueldo);
        GestorFicheros.guardarDatos("QUIMICO|" + nombre + "|" + esp + "|" + sueldo);

        int opcion = 0;
        while (opcion != 8) {
            System.out.println("\nMenu Quimico:");
            System.out.println("1 - Ver datos");
            System.out.println("2 - Calculo basico");
            System.out.println("3 - Estado sueldo");
            System.out.println("4 - Añadir elemento");
            System.out.println("5 - Trabajar (mezclar elementos)");
            System.out.println("6 - Trabajo dual (ordenar y eliminar mayor)");
            System.out.println("7 - Ver elementos");
            System.out.println("8 - Salir");
            System.out.print(">> ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());

                if (opcion == 1) {
                    qui.identificacion();
                } else if (opcion == 2) {
                    calcularBasico(qui);
                } else if (opcion == 3) {
                    System.out.println(qui.estadoSueldo());
                } else if (opcion == 4) {
                    System.out.print("Nombre del elemento: ");
                    qui.añadirElemento(sc.nextLine());
                } else if (opcion == 5) {
                    try {
                        qui.trabajar();
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    } finally {
                        System.out.println("Trabajo terminado");
                    }
                } else if (opcion == 6) {
                    try {
                        qui.trabajoDual();
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    } finally {
                        System.out.println("Trabajo dual terminado");
                    }
                } else if (opcion == 7) {
                    System.out.println("Elementos: " + qui.getElementos());
                } else if (opcion != 8) {
                    System.out.println("Opcion incorrecta");
                }

            } catch (NumberFormatException e) {
                System.out.println("Pon un numero");
                opcion = 0;
            } finally {
                System.out.println("");
            }
        }
    }

    public static void calcularBasico(Investigador inv) {
        System.out.print("Primer numero: ");
        try {
            double a = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Segundo numero: ");
            double b = Double.parseDouble(sc.nextLine().trim());
            inv.hacerCalculoBasico(a, b);
        } catch (NumberFormatException e) {
            System.out.println("Error: eso no es un numero valido");
        } finally {
            System.out.println("Calculo terminado");
        }
    }

    public static double leerSueldo() {
        double sueldo = 0;
        boolean ok = false;
        while (!ok) {
            System.out.print("Sueldo: ");
            try {
                sueldo = Double.parseDouble(sc.nextLine().trim());
                ok = true;
            } catch (NumberFormatException e) {
                System.out.println("Error: escribe un sueldo valido");
            } finally {
                if (!ok) {
                    System.out.println("Intentalo de nuevo");
                }
            }
        }
        return sueldo;
    }
}

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        AnalisisDeDatos analisis = new AnalisisDeDatos();

        int opcion;

        do {

            
            System.out.println("1. Registrar ");
            System.out.println("2. Mostrar  alumnos");
            System.out.println("3. Buscar por promedio");
            System.out.println("4. Buscar por rango promedio");
            System.out.println("5. Salir");

            opcion = leerEntero(teclado, "Selecciona una opción: ");

            switch (opcion) {
                case 1:
                    registrarAlumnos(teclado, arbol);
                    break;
                case 2:
                    analisis.mostrarTodos(arbol.getRaiz());
                    break;
                case 3:
                    buscarPromedio(teclado, arbol, analisis);
                    break;
                case 4:
                    buscarRango(teclado, arbol, analisis);
                    break;
                case 5:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("La opción no es válida.");
            }
        } while (opcion != 5);

        teclado.close();
    }

    private static void registrarAlumnos(
            Scanner teclado, ArbolBinarioBusqueda arbol) {
        int cantidad;

        do {
            cantidad = leerEntero(teclado,"¿Cuántos alumnos desea registrar?: ");

            if (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor que cero.");
            }
        } while (cantidad <= 0);

        for (int i = 0; i < cantidad; i++) {
            System.out.println("\n===== ALUMNO " + (i + 1) + " =====");

            String nombre;
            do {
                System.out.print("Nombre: ");
                nombre = teclado.nextLine().trim();

                if (nombre.isEmpty()) {
                    System.out.println("El nombre no puede estar vacío.");
                }
            } while (nombre.isEmpty());

            int edad;
            do {
                edad = leerEntero(teclado, "Edad: ");

                if (edad <= 0) {
                    System.out.println("La edad debe ser mayor que cero.");
                }
            } while (edad <= 0);

            int cantidadCalificaciones;
            do {
                cantidadCalificaciones = leerEntero(
                        teclado, "Cantidad de calificaciones: ");

                if (cantidadCalificaciones <= 0) {
                    System.out.println("Debe capturar por lo menos una calificación.");
                }
            } while (cantidadCalificaciones <= 0);

            int[] calificaciones = new int[cantidadCalificaciones];

            for (int j = 0; j < cantidadCalificaciones; j++) {
                int calificacion;

                do {
                    calificacion = leerEntero(
                            teclado, "Calificación " + (j + 1) + ": ");

                    if (calificacion < 0 || calificacion > 100) {
                        System.out.println("La calificación debe estar entre 0 y 100.");
                    }
                } while (calificacion < 0 || calificacion > 100);

                calificaciones[j] = calificacion;
            }

            Alumno alumno = new Alumno(nombre, edad, calificaciones);
            arbol.insertar(alumno);

            System.out.printf("Alumno registrado. Promedio: ",alumno.getPromedioSemestral());
        }
    }

    private static void buscarPromedio(
            Scanner teclado, ArbolBinarioBusqueda arbol,
            AnalisisDeDatos analisis) {
        if (arbol.estaVacio()) {
            System.out.println("Primero debe registrar alumnos.");
            return;
        }

        double promedio = leerDouble(teclado,"Escriba el promedio que desea buscar: ");

        System.out.println("===== RESULTADOS DE LA BÚSQUEDA =====");
        analisis.buscarPorPromedio(arbol.getRaiz(), promedio);
    }

    private static void buscarRango(
            Scanner teclado, ArbolBinarioBusqueda arbol,
            AnalisisDeDatos analisis) {
        if (arbol.estaVacio()) {
            System.out.println("Primero debe registrar alumnos.");
            return;
        }

        double minimo = leerDouble(teclado, "Promedio mínimo: ");
        double maximo = leerDouble(teclado, "Promedio máximo: ");

        if (minimo > maximo) {
            double auxiliar = minimo;
            minimo = maximo;
            maximo = auxiliar;
            System.out.println("Los valores se intercambiaron.");
        }

        System.out.println("===== ALUMNOS DENTRO DEL RANGO =====");
        analisis.buscarPorRango(arbol.getRaiz(), minimo, maximo);
    }

    private static int leerEntero(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(teclado.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada incorrecta. Escriba un entero.");
            }
        }
    }

    private static double leerDouble(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                String texto = teclado.nextLine().trim().replace(',', '.');
                return Double.parseDouble(texto);
            } catch (NumberFormatException e) {
                System.out.println("Entrada incorrecta. Escriba un número.");
            }
        }
    }
}
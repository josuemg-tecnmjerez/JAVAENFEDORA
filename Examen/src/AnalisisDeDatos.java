public class AnalisisDeDatos {
    public void mostrarTodos(Nodo raiz) {
        if (raiz == null) {
            System.out.println("No hay alumnos");
            return;
        }mostrarInorden(raiz);
    }

    private void mostrarInorden(Nodo nodo) {
        if (nodo == null) {
            return;}
        mostrarInorden(nodo.izquierdo);
        mostrarAlumno(nodo.alumno);
        mostrarInorden(nodo.derecho);
    }

    public void buscarPorPromedio(Nodo raiz, double promedio) {
        int encontrados = buscarPromedio(raiz, promedio);

        if (encontrados == 0) {
            System.out.println("No tienes alumnos con este prom");
        }
    }

    private int buscarPromedio(Nodo nodo, double promedio) {
        if (nodo == null) {
            return 0;
        }

        int encontrados = buscarPromedio(nodo.izquierdo, promedio);

        if (Double.compare(nodo.alumno.getPromedioSemestral(), promedio) == 0) {
            mostrarAlumno(nodo.alumno);
            encontrados++;
        }

        encontrados += buscarPromedio(nodo.derecho, promedio);
        return encontrados;
    }

    public void buscarPorRango(Nodo raiz, double minimo, double maximo) {
        int encontrados = buscarRango(raiz, minimo, maximo);

        if (encontrados == 0) {
            System.out.println("No hay alumnos dentro de ese rango.");
        }
    }

    private int buscarRango(Nodo nodo, double minimo, double maximo) {
        if (nodo == null) {
            return 0;
        }

        int encontrados = buscarRango(nodo.izquierdo, minimo, maximo);
        double promedio = nodo.alumno.getPromedioSemestral();

        if (promedio >= minimo && promedio <= maximo) {
            mostrarAlumno(nodo.alumno);
            encontrados++;
        }

        encontrados += buscarRango(nodo.derecho, minimo, maximo);
        return encontrados;
    }

    private void mostrarAlumno(Alumno alumno) {
        System.out.println("Nombre " + alumno.getNombre());
        System.out.println("Edad" + alumno.getEdad());
        System.out.println("Promedio " +alumno.getPromedioSemestral());
                
                
    }
}
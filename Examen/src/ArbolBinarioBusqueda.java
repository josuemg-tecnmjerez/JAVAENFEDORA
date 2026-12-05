public class ArbolBinarioBusqueda {
    private Nodo raiz;

    public Nodo getRaiz() {
        return raiz;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    public void insertar(Alumno alumno) {
        raiz = insertar(raiz, alumno);
    }

    private Nodo insertar(Nodo actual, Alumno alumno) {
        if (actual == null) {
            return new Nodo(alumno);
        }

        if (alumno.getPromedioSemestral()
                < actual.alumno.getPromedioSemestral()) {
            actual.izquierdo = insertar(actual.izquierdo, alumno);
        } else {
            actual.derecho = insertar(actual.derecho, alumno);
        }

        return actual;
    }
}
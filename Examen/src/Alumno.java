public class Alumno {
    private String nombre;
    private int edad;
    private int[] calificaciones;

    public Alumno(String nombre, int edad, int[] calificaciones) {
        this.nombre = nombre;
        this.edad = edad;
        this.calificaciones = calificaciones.clone();
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPromedioSemestral() {
        int suma = 0;

        for (int calificacion : calificaciones) {
            suma += calificacion;
        }

        return (double) suma / calificaciones.length;
    }
}
public class Prestamo {
    private Aprendiz aprendiz;
    private Equipo equipo;
    private String fechaPrestamo;
    private String fechaDevolucion;
    private boolean activo;

    public Prestamo(Aprendiz aprendiz, Equipo equipo, String fechaPrestamo) {
        if (!equipo.isDisponible()) {
            throw new IllegalArgumentException("El equipo no está disponible");
        }
        this.aprendiz = aprendiz;
        this.equipo = equipo;
        this.fechaPrestamo = fechaPrestamo;
        this.activo = true;

        equipo.marcarPrestado();
    }

    public boolean isActivo() {
        return activo;
    }

    public void cerrar(String fechaDevolucion) {
        if (!activo) {
            throw new IllegalStateException("El préstamo ya fue cerrado");
        }
        this.fechaDevolucion = fechaDevolucion;
        this.activo = false;
        equipo.marcarDevuelto();
    }

    public void mostrar() {
        System.out.println("Aprendiz: " + aprendiz.getNombre() +
                " | Equipo: " + equipo.getCodigo() +
                " | Fecha: " + fechaPrestamo);
    }
}
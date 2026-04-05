import java.util.ArrayList;

public class InventarioPrestamos {
    private ArrayList<Aprendiz> aprendices = new ArrayList<>();
    private ArrayList<Equipo> equipos = new ArrayList<>();
    private ArrayList<Prestamo> prestamos = new ArrayList<>();

    // Registrar
    public void registrarAprendiz(Aprendiz a) {
        aprendices.add(a);
    }

    public void registrarEquipo(Equipo e) {
        equipos.add(e);
    }

    // Buscar
    public Aprendiz buscarAprendiz(String documento) {
        for (Aprendiz a : aprendices) {
            if (a.getDocumento().equals(documento)) {
                return a;
            }
        }
        return null;
    }

    public Equipo buscarEquipo(String codigo) {
        for (Equipo e : equipos) {
            if (e.getCodigo().equals(codigo)) {
                return e;
            }
        }
        return null;
    }

    // Listar
    public void listarEquipos() {
        for (Equipo e : equipos) {
            System.out.println(e.getCodigo() + " - Disponible: " + e.isDisponible());
        }
    }

    public void listarPrestamosActivos() {
        for (Prestamo p : prestamos) {
            if (p.isActivo()) {
                p.mostrar();
            }
        }
    }

    // Prestar
    public void prestarEquipo(String documento, String codigo) {
        Aprendiz a = buscarAprendiz(documento);
        Equipo e = buscarEquipo(codigo);

        if (a == null) {
            throw new IllegalArgumentException("Aprendiz no existe");
        }
        if (e == null) {
            throw new IllegalArgumentException("Equipo no existe");
        }
        if (!e.isDisponible()) {
            throw new IllegalStateException("Equipo no disponible");
        }

        Prestamo p = new Prestamo(a, e, "HOY");
        prestamos.add(p);
    }

    // Devolver
    public void devolverEquipo(int index) {
        if (index < 0 || index >= prestamos.size()) {
            throw new IllegalArgumentException("Préstamo no existe");
        }

        Prestamo p = prestamos.get(index);

        if (!p.isActivo()) {
            throw new IllegalStateException("Ya está cerrado");
        }

        p.cerrar("HOY");
    }
}
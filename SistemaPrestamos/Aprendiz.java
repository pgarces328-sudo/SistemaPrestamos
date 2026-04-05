public class Aprendiz {
    private String documento;
    private String nombre;
    private String ficha;
    private String telefono;

    public Aprendiz(String documento, String nombre, String ficha, String telefono) {
        setDocumento(documento);
        this.nombre = nombre;
        this.ficha = ficha;
        setTelefono(telefono);
    }

    public String getDocumento() {
        return documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setDocumento(String documento) {
        if (documento == null || documento.isEmpty()) {
            throw new IllegalArgumentException("El documento no puede estar vacío");
        }
        this.documento = documento;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.length() < 10) {
            throw new IllegalArgumentException("El teléfono debe tener al menos 10 dígitos");
        }
        this.telefono = telefono;
    }

    public void mostrarInformacion() {
        System.out.println("Aprendiz: " + nombre + " | Documento: " + documento + " | Tel: " + telefono);
    }
}
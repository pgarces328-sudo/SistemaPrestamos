import java.util.Scanner;

public class MainSistema {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InventarioPrestamos sistema = new InventarioPrestamos();

        int op;

        do {
            System.out.println("\n1. Registrar aprendiz");
            System.out.println("2. Registrar equipo");
            System.out.println("3. Listar equipos");
            System.out.println("4. Prestar equipo");
            System.out.println("5. Listar prestamos activos");
            System.out.println("6. Devolver equipo");
            System.out.println("7. Salir");

            op = sc.nextInt();

            try {
                switch (op) {
                    case 1:
                        System.out.print("Documento: ");
                        String d = sc.next();
                        System.out.print("Nombre: ");
                        String n = sc.next();
                        System.out.print("Ficha: ");
                        String f = sc.next();
                        System.out.print("Telefono: ");
                        String t = sc.next();

                        sistema.registrarAprendiz(new Aprendiz(d, n, f, t));
                        break;

                    case 2:
                        System.out.print("Codigo: ");
                        String c = sc.next();
                        System.out.print("Nombre: ");
                        String nom = sc.next();
                        System.out.print("Categoria: ");
                        String cat = sc.next();

                        sistema.registrarEquipo(new Equipo(c, nom, cat));
                        break;

                    case 3:
                        sistema.listarEquipos();
                        break;

                    case 4:
                        System.out.print("Documento aprendiz: ");
                        String doc = sc.next();
                        System.out.print("Codigo equipo: ");
                        String cod = sc.next();

                        sistema.prestarEquipo(doc, cod);
                        break;

                    case 5:
                        sistema.listarPrestamosActivos();
                        break;

                    case 6:
                        System.out.print("Indice prestamo: ");
                        int i = sc.nextInt();

                        sistema.devolverEquipo(i);
                        break;
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (op != 7);
    }
}
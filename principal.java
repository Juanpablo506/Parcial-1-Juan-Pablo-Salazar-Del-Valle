import java.util.Scanner;

public class principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        metodos m = new metodos();
        boolean seguir = true;

        System.out.println("Ingrese la dimension de la matriz: ");
        int n = sc.nextInt();
        sc.nextLine();
        objProductos[][] p = new objProductos[n][n];
        objProductos[] disponibles = null;

        while (seguir) {
            System.out.println("\n--- Bienvenido a Yamaha---");
            System.out.println("1) Ingresar productos");
            System.out.println("2) Filtrar productos disponibles");
            System.out.println("3) Mostrar todos los productos");
            System.out.println("4) Mostrar productos disponibles");
            System.out.println("5) Salir");

            switch (sc.nextInt()) {
                case 1:
                    sc.nextLine();
                    p = m.IngresarProductos(p, sc);
                    break;
                case 2:
                    disponibles = m.filtrarDisponibilidad(p);
                    System.out.println("Productos disponibles filtrados: " + disponibles.length);
                    break;
                case 3:
                    m.mostrarProductos(p);
                    break;
                case 4:
                    if (disponibles != null) {
                        for (int i = 0; i < disponibles.length; i++) {
                            System.out.println("Nombre: " + disponibles[i].getNombre());
                            System.out.println("Descripcion: " + disponibles[i].getDescripcion());
                            System.out.println("Precio: " + disponibles[i].getPrecio());
                            System.out.println("-----------------------------");
                        }
                    } else {
                        System.out.println("Primero filtre los productos.");
                    }
                    break;
                case 5:
                    System.out.println("Hasta luego!");
                    seguir = false;
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        }
    }
}

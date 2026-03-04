import java.util.Scanner;
public class metodos {

    public objProductos[][] IngresarProductos(objProductos[][] p, Scanner sc){
        for (int i = 0; i < p.length; i++) {
            for (int j = 0; j < p[i].length; j++) {
                objProductos o = new objProductos();

                System.out.println("Ingrese el nombre del producto: ");
                o.setNombre(sc.next());

                System.out.println("Ingrese la descripcion del producto");
                o.setDescripcion(sc.next());

                System.out.println("Ingrese el precio del producto: ");
                o.setPrecio(sc.nextDouble());
                sc.nextLine();

                System.out.println("Esta disponible? 1) Si  0) No");
                int opcion = sc.nextInt();
                sc.nextLine();
                o.setDisponibilidad(opcion == 1);

                p[i][j] = o;
                 
            }  
        }
        return p;
    } 

    
    public objProductos[] filtrarDisponibilidad (objProductos[][] p) {
        int contador = 0;
        for (int i = 0; i < p.length; i++) {
            for (int j = 0; j < p[i].length; j++) {
                if (p[i][j].isDisponibilidad()) {
                    contador++;
                }
            }
        }

        objProductos[] disponibles = new objProductos[contador];
        int posicion = 0;
        for (int i = 0; i < p.length; i++){
            for (int j = 0; j < p[i].length; j++) {
                if (p[i][j].isDisponibilidad()) {
                    disponibles[posicion] = p[i][j];
                    posicion++;
                }
            }   
        }
        return disponibles;
    }

        public void mostrarProductos(objProductos[][] p) {
        for (int i = 0; i < p.length; i++) {
            for (int j = 0; j < p[i].length; j++) {
                System.out.println("Nombre: " + p[i][j].getNombre());
                System.out.println("Descripcion: " + p[i][j].getDescripcion());
                System.out.println("Precio: " + p[i][j].getPrecio());
                System.out.println("Disponibilidad: " + (p[i][j].isDisponibilidad() ? "Si" : "No"));
                System.out.println("----------------------------------------------------");
            }
        }
    }
}

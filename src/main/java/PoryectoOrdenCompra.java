import model.Cliente;
import model.OrdenCompra;
import model.Producto;

import java.util.Date;

public class PoryectoOrdenCompra {

    public static void main(String[] args) {
        System.out.println("...");


        OrdenCompra orden1 = new OrdenCompra("Compra de componentes PC");
        orden1.setCliente(new Cliente("Mauricio", "Sepulveda"));
        orden1.setFecha(new Date());

        orden1.addProducto(new Producto("Nvidia","GTX", 129900));
        orden1.addProducto(new Producto("ASUS","ROG ELITE", 150000));
        orden1.addProducto(new Producto("ASUS","ROG ELITE", 150000));
        orden1.addProducto(new Producto("ASUS","ROG ELITE", 150000));

        OrdenCompra orden2 = new OrdenCompra("Compras hogar");
        orden2.setCliente(new Cliente("Teresa", "Losandes"));
        orden2.setFecha(new Date());

        orden2.addProducto(new Producto("Madensa", "Cocina", 80000));
        orden2.addProducto(new Producto("Toyotomi", "Estufa", 50000));
        orden2.addProducto(new Producto("Grill", "Parrilla Electrica", 13000));
        orden2.addProducto(new Producto("LG", "Lavadora", 230000));

        OrdenCompra orden3 = new OrdenCompra("Compras exterior");
        orden3.setCliente(new Cliente("Rafael", "hernandez"));
        orden3.setFecha(new Date());

        orden3.addProducto(new Producto("Generica", "Manguera", 1500));
        orden3.addProducto(new Producto("Generica", "Luces", 6990));
        orden3.addProducto(new Producto("Generica", "Sillas", 15990));
        orden3.addProducto(new Producto("Generica", "Figuras exterior", 11990));

        OrdenCompra[] ordenes = {orden1,orden2,orden3};

        for (OrdenCompra orden : ordenes){
            System.out.println("Folio: "+ orden.getId());
            System.out.println("Cliente: "+ orden.getCliente());
            System.out.println("Descripción: "+ orden.getDescripcion());
            System.out.println("Fecha: "+ orden.getFecha());
            System.out.println("Total: "+ orden.total());

            int i = 1;
            for (Producto p : orden.getProductos()){
                System.out.println("Producto: "+ i + " "+ p.getNombre()+ " "+ p.getFabricante()+ " "+" Precio: "+ p.getPrecio());
                i++;
            }
            System.out.println("--------- Siguiente-----------");


        }



        /* Pruebas realizadas
        Cliente mauricio = new Cliente("Pedro", "Gonzales");
        OrdenCompra compraMauricio = new OrdenCompra("Cosas que pasa");
        compraMauricio.addProducto(new Producto("Mantequilla", "Soprole", 1590));
        compraMauricio.addProducto(new Producto("Soproval", "jamon", 800));
        compraMauricio.addProducto(new Producto("GreatValue", "Aceite maravilla", 800));
        compraMauricio.getCliente();

        System.out.println("Compra total es: "+ compraMauricio.total());
        */


    }
}

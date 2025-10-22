package model;

import java.util.Date;


public class OrdenCompra {


    private Integer id;
    private String descripcion;
    private Date fecha;
    private Cliente cliente;
    private Producto[] productos = new Producto[4];
    private static Integer ultimoId = 0;
    private int contador = 0;

    //CONSTRUCTOR

    public OrdenCompra(String descripcion) {
        // Solo se inicializa con descripcion
        this.descripcion = descripcion;
        //this.id = id + ultimoId;
        this.id = ultimoId++;
    }


    //GETTER
    public Integer getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Producto[] getProductos() {
        return productos;
    }

    //SETTER
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    //METODOS

    public void addProducto(Producto productos) {
        this.productos[contador++] = productos;
    }

    public int total() {
        int total = 0;
        for (int i = 0; i < productos.length; i++) {
            total += productos[i].getPrecio();

        }
        return total;
    }
}
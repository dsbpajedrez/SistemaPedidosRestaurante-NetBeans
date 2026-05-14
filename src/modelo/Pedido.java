/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author David
 */
public class Pedido {

    private int numeroPedido;
    private String nombrePlato;
    private String categoria;
    private int cantidad;
    private String metodoEntrega;
    private String direccion;

    public Pedido(int numeroPedido, String nombrePlato, String categoria,
                  int cantidad, String metodoEntrega, String direccion) {

        this.numeroPedido = numeroPedido;
        this.nombrePlato = nombrePlato;
        this.categoria = categoria;
        this.cantidad = cantidad;
        this.metodoEntrega = metodoEntrega;
        this.direccion = direccion;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public String getNombrePlato() {
        return nombrePlato;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getMetodoEntrega() {
        return metodoEntrega;
    }

    public String getDireccion() {
        return direccion;
    }
}

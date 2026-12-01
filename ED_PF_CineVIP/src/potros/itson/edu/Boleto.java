/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package potros.itson.edu;

/**
 *
 * @author Jazie
 */
public class Boleto {
    private String cliente;
    private String funcion;
    private String asiento;
    private double precio;

    public Boleto(String cliente, String funcion, String asiento, double precio) {
        this.cliente = cliente;
        this.funcion = funcion;
        this.asiento = asiento;
        this.precio = precio;
    }

    public String getCliente() {
        return cliente;
    }

    public String getFuncion() {
        return funcion;
    }

    public String getAsiento() {
        return asiento;
    }

    public double getPrecio() {
        return precio;
    }
}

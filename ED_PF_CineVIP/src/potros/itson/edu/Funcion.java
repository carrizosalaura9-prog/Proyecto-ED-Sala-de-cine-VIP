/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package potros.itson.edu;

/**
 *
 * @author Jazie
 */
public class Funcion {
    private String nombre;
    private Boleto[][] asientos; // Matriz 4x4 para los 16 asientos VIP
    private int boletosVendidos;
    private double gananciaTotal;

    public Funcion(String nombre) {
        this.nombre = nombre;
        this.asientos = new Boleto[4][4];
        this.boletosVendidos = 0;
        this.gananciaTotal = 0.0;
    }
    
    public Boleto vaciarAsiento(int fila, int col) {
        Boleto boletoEliminado = asientos[fila][col];
        if (boletoEliminado != null) {
            asientos[fila][col] = null;
            boletosVendidos--;
            gananciaTotal -= boletoEliminado.getPrecio();
        }
        return boletoEliminado;
    }
    public boolean estaOcupado(int fila, int columna) {
        return asientos[fila][columna] != null;
    }

    public void ocuparAsiento(int fila, int columna, Boleto boleto) {
        asientos[fila][columna] = boleto;
        boletosVendidos++;
        gananciaTotal += boleto.getPrecio();
    }

    public String getNombre() {
        return nombre;
    }

    public int getBoletosVendidos() {
        return boletosVendidos;
    }

    public double getGananciaTotal() {
        return gananciaTotal;
    }
}

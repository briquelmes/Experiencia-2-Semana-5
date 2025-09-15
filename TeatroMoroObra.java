package sistema_teatro_moro_s5;

import java.util.ArrayList;

/**
 *
 * @author Benjamin Riquelme
 */
public class TeatroMoroObra {
    
    // Variables estaticas
    public static final String NOMBRE_TEATRO = "Teatro Moro";
    public static int TOTAL_INGRESOS = 0;
    public static int TOTAL_ENTRADAS_VENDIDAS = 0;
    
    // Variables de instancia
    private String nombreObra;
    private int capacidadSala;
    private Entrada[] entradas;
    private int entradasDisponibles;
    private int precioVIP;
    private int precioPlatea;
    private int precioGeneral;

    public TeatroMoroObra(String nombreObra, int capacidadSala, int precioVIP, int precioPlatea, int precioGeneral) {
        this.nombreObra = nombreObra;
        this.capacidadSala = capacidadSala;
        this.entradasDisponibles = capacidadSala;
        this.precioVIP = precioVIP;
        this.precioPlatea = precioPlatea;
        this.precioGeneral = precioGeneral;
        this.entradas = new Entrada[capacidadSala];
    }
    
    public void eliminarEntrada(Entrada e) {
        for (int i = 0; i < entradas.length; i++) {
            if(entradas[i] != null && entradas[i].getIdEntrada() == e.getIdEntrada()) {
                entradas[i] = null;
                entradasDisponibles++;
                System.out.println("Entrada eliminada con éxito.");
                break;
            }
        }
    }
    
    public void mostrarEntradasNormal() {
        for (int i = 0; i < entradas.length; i++) {
            if(entradas[i] != null) {
                if(entradas[i].getTipoEntrada().equalsIgnoreCase("Normal")) {
                System.out.println(entradas[i]);      
                } 
            }
        }
    }
    
    public void mostrarEntradasTerceraEdad() {
        for (int i = 0; i < entradas.length; i++) {
            if(entradas[i] != null) {
                if(entradas[i].getTipoEntrada().equalsIgnoreCase("Tercera Edad")) {
                System.out.println(entradas[i]);      
                } 
            }
        }
    }
    
    public void mostrarEntradasEstudiante() {
        for (int i = 0; i < entradas.length; i++) {
            if(entradas[i] != null) {
                if(entradas[i].getTipoEntrada().equalsIgnoreCase("Estudiante")) {
                System.out.println(entradas[i]);      
                } 
            }
        }
    }
    
    public void mostrarEntradasGeneral() {
        for (int i = 0; i < entradas.length; i++) {
            if(entradas[i] != null) {
                if(entradas[i].getUbicacionEntrada().equalsIgnoreCase("General")) {
                System.out.println(entradas[i]);      
                } 
            }
        }
    }
    
    public void mostrarEntradasPlatea() {
        for (int i = 0; i < entradas.length; i++) {
            if(entradas[i] != null) {
                if(entradas[i].getUbicacionEntrada().equalsIgnoreCase("Platea")) {
                System.out.println(entradas[i]);      
                } 
            }
        }
    }
    
    public void mostrarEntradasVIP() {
        for (int i = 0; i < entradas.length; i++) {
            if(entradas[i] != null) {
                if(entradas[i].getUbicacionEntrada().equalsIgnoreCase("VIP")) {
                System.out.println(entradas[i]);      
                } 
            }
        }
    }
    
    public Entrada buscarId(int id) {
        for (Entrada e : entradas) {
            if(e != null) {
                if(e.getIdEntrada() == id) {
                    return e;
                }     
            }
        }
        return null;
    }
    
    public void actualizarTotalIngresos(int monto) {
        TOTAL_INGRESOS += monto;
    }
    
    public void venderEntradas(int cantidad, String tipoEntrada, String ubicacionEntrada) {
        if (cantidad > entradasDisponibles) {
            System.out.println("No hay suficientes entradas disponibles.");
            return;
        }
        
        for (int i = 0; i < cantidad; i++) {
            int id = this.capacidadSala - entradasDisponibles + 1; // ID único secuencial
            entradas[this.capacidadSala - entradasDisponibles] = new Entrada(id, tipoEntrada, ubicacionEntrada);
            entradasDisponibles--; // reducimos entradas disponibles
            TOTAL_ENTRADAS_VENDIDAS++;
        }
        
        if(tipoEntrada.equalsIgnoreCase("Estudiante")) {
            System.out.println("Descuento del 10% aplicado por ser estudiante.");
        } else if(tipoEntrada.equalsIgnoreCase("Tercera Edad")) {
            System.out.println("Descuento del 15% aplicado por ser de la tercera edad.");
        } else {
            System.out.println("No se aplican descuentos por tipo.");
        }
    }
    
    public String getNombreObra() {
        return nombreObra;
    }

    public int getPrecioVIP() {
        return precioVIP;
    }

    public int getPrecioPlatea() {
        return precioPlatea;
    }

    public int getPrecioGeneral() {
        return precioGeneral;
    }

    public int getEntradasDisponibles() {
        return entradasDisponibles;
    }
    
    
    


    
}

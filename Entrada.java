package sistema_teatro_moro_s5;

/**
 *
 * @author Benjamin Riquelme
 */
public class Entrada {
    private int idEntrada;
    private String tipoEntrada;
    private String ubicacionEntrada;

    public Entrada(int idEntrada, String tipoEntrada, String ubicacionEntrada) {
        this.idEntrada = idEntrada;
        this.tipoEntrada = tipoEntrada;
        this.ubicacionEntrada = ubicacionEntrada;
    }

    public int getIdEntrada() {
        return idEntrada;
    }

    public String getTipoEntrada() {
        return tipoEntrada;
    }

    public String getUbicacionEntrada() {
        return ubicacionEntrada;
    }

    @Override
    public String toString() {
        return "ID: " + idEntrada + " | TIPO: " + tipoEntrada + " | UBICACIÓN: " + ubicacionEntrada;
    }

    
    
    
    
    
    
}

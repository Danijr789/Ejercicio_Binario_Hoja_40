package catastrofes;

import java.util.ArrayList;

public class Catastrofe {

    protected String nombre;
    protected String direccion;
    protected double metros;
    protected int numero_catastro;
    private static int contador=0;
    protected boolean eliminado;

    public Catastrofe(String nombre, String direccion, double metros){
        this.nombre=nombre;
        this.direccion=direccion;
        this.metros=metros;
        contador++;
        this.numero_catastro=contador;
        eliminado=false;
    }

    @Override
    public String toString() {
        return nombre + " " + direccion + " " + metros + " " + numero_catastro + " " + eliminado;
    }
}

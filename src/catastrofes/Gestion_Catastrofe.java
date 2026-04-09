package catastrofes;

import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;

public class Gestion_Catastrofe {
    ArrayList<Catastrofe> lista;


    public Gestion_Catastrofe(){
        lista=new ArrayList<>();
    }

    public void anadir_catastro(String nombre, String direccion, double metros){
        Catastrofe c1=new Catastrofe(nombre,direccion,metros);
        lista.add(c1);
    }

    public void modificar_catastro(int numero_catastro){
        System.out.println("Escribe el nombre");

    }

    public void listar_catastrofe(){
        for (Catastrofe lista_catastrofe:lista){
            if (!lista_catastrofe.eliminado){
                System.out.println(lista_catastrofe);
            }
        }
    }

    public void listar_un_catastro(int numero_catastro){
        for (Catastrofe catastrofe_individual:lista){
            if (numero_catastro==catastrofe_individual.numero_catastro && !catastrofe_individual.eliminado){
                System.out.println(catastrofe_individual);
            }
            else{
                System.out.println("No se encontró el catastro");
            }
        }
    }

    public void borrar_catastro(int numero_catastro){
        Iterator<Catastrofe> it=lista.iterator();
        while (it.hasNext()){
            Catastrofe catastrofe_individual=it.next();
            if (numero_catastro==catastrofe_individual.numero_catastro){
                catastrofe_individual.eliminado=true;
            }
        }
    }

    public void recuperar_catastro(int numero_catastro){
        Iterator<Catastrofe> it=lista.iterator();
        while (it.hasNext()){
            Catastrofe catastrofe_individual=it.next();
            if (numero_catastro==catastrofe_individual.numero_catastro){
                catastrofe_individual.eliminado=false;
            }
        }
    }


    public void guardar_fichero(){
        File f=new File("catastrofe.dat");
        try(ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream(f))) {
        for (Catastrofe lista_catastrofe:lista){
            System.out.println(lista_catastrofe);
            out.writeObject(lista_catastrofe);
        }
        }catch (FileNotFoundException fnfe){
            System.out.println("Error en el fichero");
        }catch (IOException ioe){
            System.out.println("Error en el fichero inesperado");
        }
    }
}

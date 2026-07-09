package org.example;

import com.sun.source.doctree.SeeTree;

import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String Nombre;
    private Direccion direccion;
    List<Grupos> listagrupos;

    public Universidad(String nombre, Direccion direccion, List<Grupos> listagrupos) {
        Nombre = nombre;
        this.direccion = direccion;
        this.listagrupos = listagrupos;
    }

    public List<Grupos> getListagrupos() {
        return listagrupos;
    }
    //

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }


}

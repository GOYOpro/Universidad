package org.example;

import java.util.ArrayList;
import java.util.List;

public class Grupos {
    private  int grado;
    private  String seccion;
    private  String turno;
    private List<Alumnos> listaalumnos;
    private List<Materia> listamaterias;

    public Grupos(int grado, String seccion, String turno, List<Alumnos> listaalumnos, List<Materia> listamaterias) {
        this.grado = grado;
        this.seccion = seccion;
        this.turno = turno;
        this.listaalumnos = listaalumnos;
        this.listamaterias = listamaterias;
    }

    public List<Materia> getListamaterias() {
        return listamaterias;
    }

    public List<Alumnos> getListaalumnos(){
        return listaalumnos;
    }


    public int getGrado() {
        return grado;
    }

    public void setGrado(int grado) {
        this.grado = grado;
    }

    public String getSeccion() {
        return seccion;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    @Override
    public String toString() {
        return "Grupos{" +
                "grado=" + grado +
                ", seccion='" + seccion + '\'' +
                ", turno='" + turno + '\'' +
                ", listaalumnos=" + listaalumnos +
                '}';
    }
}

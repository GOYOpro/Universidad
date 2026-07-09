package org.example;

import java.util.ArrayList;
import java.util.List;

public class Listas {
    List<Grupos> grupos = new ArrayList<>();
    List<Alumnos> alumnos = new ArrayList<>();
    List<Materia> materias = new ArrayList<>();
    List<Profesor> profesores = new ArrayList<>();
    List<Direccion> direccion = new ArrayList<Direccion>();

    //---------------------------------------------//


    public List<Direccion> getDireccion() {
        return direccion;
    }

    public  void AgregarDireccion(Direccion direccion1) {
        direccion.add(direccion1);
    }

    //---------------------------------------------//
    public List<Grupos> getGrupos() {
        return grupos;
    }

    public void AgergarGrupos(Grupos g){
        grupos.add(g);
    }
//--------------------------------------------------//
    public List<Alumnos> getAlumnos() {
        return alumnos;
    }

    public void AgregarAlumnos(Alumnos a){
        this.alumnos.add(a);
    }
    //------------------------------------------------//
    public List<Materia> getMaterias() {
        return materias;
    }

    public void AgregarMaterias(Materia m){
        materias.add(m);
    }
    //-----------------------------------------------//

    public List<Profesor> getProfesores() {
        return profesores;
    }

    public void AgregarProfesores(Profesor p){
        profesores.add(p);
    }
    //------------------------------------------------//
    public Grupos SeccionGrupo(String Seccion){
        for (Grupos g : this.grupos){
            if (g.getSeccion().equals(Seccion)){
                System.out.println("Grupos:" + g.getSeccion());
                return g;
            }
        }
        return null;
    }
    public  Grupos GradoGrupo(int Grado){
        for (Grupos grupos1 : this.grupos){
            if(grupos1.getGrado() == Grado){
                System.out.println("Grado del gurpo: " + grupos1.getGrado());
                return  grupos1;
            }
        }
        return null;
    }

    //------------------------------------------------------//
    public Alumnos MatriculaAlumno (int matricula){
        for (Alumnos a : this.alumnos){
            if (a.getMatricula() == matricula){
                System.out.println("Matricula: " + a.getMatricula());
                return a;
            }
        }
       return null;
    }

    public Alumnos CantidadAlumnos (int cantidad){
        for (int i = 0; i < alumnos.size(); i++){
            System.out.println("Cantidad de alumnos en el grupo: " + cantidad);
        }
     return  null;
    }

}

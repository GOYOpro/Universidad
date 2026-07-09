package org.example;

import java.util.PrimitiveIterator;

public class Alumnos {
private int matricula;
private String Nombre;
private String Apellido;
private int Telefono;
private String Correo;
private String Sexo;



    public Alumnos(int matricula, String nombre, String apellido, int telefono, String correo, String sexo) {
        this.matricula = matricula;
        Nombre = nombre;
        Apellido = apellido;
        Telefono = telefono;
        Correo = correo;
        Sexo = sexo;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String apellido) {
        Apellido = apellido;
    }

    public int getTelefono() {
        return Telefono;
    }

    public void setTelefono(int telefono) {
        Telefono = telefono;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String correo) {
        Correo = correo;
    }

    public String getSexo() {
        return Sexo;
    }

    public void setSexo(String sexo) {
        Sexo = sexo;
    }

    @Override
    public String toString() {
        return "Alumnos{" +
                "matricula='" + matricula + '\'' +
                ", Nombre='" + Nombre + '\'' +
                ", Apellido='" + Apellido + '\'' +
                ", Telefono=" + Telefono +
                ", Correo='" + Correo + '\'' +
                ", Sexo='" + Sexo + '\'' +
                '}';
    }
}

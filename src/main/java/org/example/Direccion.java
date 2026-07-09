package org.example;

public class Direccion {
    private String Estado;
    private String Ciudad;
    private String Colonia;
    private String Calle;
    private int CP;

    public Direccion(String estado, String ciudad, String colonia, String calle, int CP) {
        Estado = estado;
        Ciudad = ciudad;
        Colonia = colonia;
        Calle = calle;
        this.CP = CP;
    }

    public String getEstado() {
        return Estado;
    }

    public void setEstado(String estado) {
        Estado = estado;
    }

    public String getCiudad() {
        return Ciudad;
    }

    public void setCiudad(String ciudad) {
        Ciudad = ciudad;
    }

    public String getColonia() {
        return Colonia;
    }

    public void setColonia(String colonia) {
        Colonia = colonia;
    }

    public String getCalle() {
        return Calle;
    }

    public void setCalle(String calle) {
        Calle = calle;
    }

    public int getCP() {
        return CP;
    }

    public void setCP(int CP) {
        this.CP = CP;
    }

    @Override
    public String toString() {
        return "Direccion{" +
                "Estado='" + Estado + '\'' +
                ", Ciudad='" + Ciudad + '\'' +
                ", Colonia='" + Colonia + '\'' +
                ", Calle='" + Calle + '\'' +
                ", CP=" + CP +
                '}';
    }
}

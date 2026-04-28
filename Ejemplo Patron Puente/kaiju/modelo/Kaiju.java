package kaiju.modelo;

import kaiju.comportamiento.AtaqueBehavior;

public abstract class Kaiju {
    protected AtaqueBehavior ataqueBehavior; 
    protected String nombre;

    public Kaiju(String nombre, AtaqueBehavior ataqueBehavior) {
        this.nombre = nombre;
        this.ataqueBehavior  = ataqueBehavior;
    }

    public abstract String rugir();

    public String atacar() {
        return ataqueBehavior.ejecutarAtaque(this.nombre);
    }

    public void setAtaqueBehavior(AtaqueBehavior nuevoAtaque) {
        this.ataqueBehavior = nuevoAtaque;
    }

    public abstract Kaiju evolucionar();

    public abstract String getImagen();
    public abstract String getSonido();
    public abstract String getMensaje();

    public String getNombre() {
        return nombre;
    }
}
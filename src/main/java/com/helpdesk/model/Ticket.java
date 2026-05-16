package main.java.com.helpdesk.model;

public abstract class Ticket {

    protected String descripcion;

    public Ticket(String descripcion) {
        this.descripcion = descripcion;
    }

    public abstract void tipoIncidente();
}
package main.java.com.helpdesk.model;

public class SoftwareTicket extends Ticket {

    public SoftwareTicket(String descripcion) {
        super(descripcion);
    }

    @Override
    public void tipoIncidente() {
        System.out.println("Incidente de Software");
    }
}
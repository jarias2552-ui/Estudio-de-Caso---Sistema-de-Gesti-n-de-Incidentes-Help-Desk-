package main.java.com.helpdesk.model;

public class NetworkTicket extends Ticket {

    public NetworkTicket(String descripcion) {
        super(descripcion);
    }

    @Override
    public void tipoIncidente() {
        System.out.println("Incidente de Red");
    }
}
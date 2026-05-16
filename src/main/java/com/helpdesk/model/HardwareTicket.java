package main.java.com.helpdesk.model;

public class HardwareTicket extends Ticket {

    public HardwareTicket(String descripcion) {
        super(descripcion);
    }

    @Override
    public void tipoIncidente() {
        System.out.println("Incidente de Hardware");
    }
}
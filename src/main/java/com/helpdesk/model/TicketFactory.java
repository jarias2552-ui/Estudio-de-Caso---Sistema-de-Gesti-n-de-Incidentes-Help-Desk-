package main.java.com.helpdesk.model;

public class TicketFactory {

    public static Ticket crearTicket(String tipo, String descripcion) {

        switch(tipo.toLowerCase()) {

            case "hardware":
                return new HardwareTicket(descripcion);

            case "software":
                return new SoftwareTicket(descripcion);

            case "red":
                return new NetworkTicket(descripcion);

            default:
                throw new IllegalArgumentException("Tipo inválido");
        }
    }
}
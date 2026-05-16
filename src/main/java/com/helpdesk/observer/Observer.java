package main.java.com.helpdesk.observer;

import main.java.com.helpdesk.model.Ticket;

public interface Observer {
    void actualizar(Ticket ticket);
}
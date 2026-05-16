package main.java.com.helpdesk.controller;

public class TicketManager {

    private static TicketManager instance;

    private TicketManager() {
        // constructor privado
    }

    public static TicketManager getInstance() {
        if (instance == null) {
            instance = new TicketManager();
        }
        return instance;
    }
}
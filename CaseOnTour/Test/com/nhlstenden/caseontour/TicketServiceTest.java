package com.nhlstenden.caseontour;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TicketServiceTest
{

    @Test
    void getTotalRevenueInEuro_1ConcertWithDefaultTicketPriceWith1SoldTicket_Equals50 ()
    {
        Artist artist1 = new Artist("Kanye west", "rap");
        Venue venue = new Venue("California stage", "California", 50);
        Concert concert1 = new Concert(artist1, venue, LocalDate.of(2027,7,10));
        List<Ticket> tickets = new ArrayList<>();
        Ticket ticket = new Ticket(concert1);
        tickets.add(ticket);
        concert1.setSoldTickets(tickets);
        TourManager tourManager = new TourManager("Kristian", 1);
        tourManager.getConcerts().add(concert1);
        TicketService ticketService = new TicketService(tourManager);

        assertEquals(50,ticketService.getTotalRevenueInEuro(artist1.getName()));
    }

    @Test
    void getTotalRevenueInEuro_1ConcertWithDefaultTicketPriceWithNoSoldTicktes_Equals0 ()
    {
        Artist artist1 = new Artist("Kanye west", "rap");
        Venue venue = new Venue("California stage", "California", 50);
        Concert concert1 = new Concert(artist1, venue, LocalDate.of(2027,7,10));
        TourManager tourManager = new TourManager("Kristian", 1);
        tourManager.getConcerts().add(concert1);
        TicketService ticketService = new TicketService(tourManager);

        assertEquals(0,ticketService.getTotalRevenueInEuro(artist1.getName()));
    }
}
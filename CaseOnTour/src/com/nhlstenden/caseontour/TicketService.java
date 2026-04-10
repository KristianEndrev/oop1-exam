package com.nhlstenden.caseontour;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TicketService
{
    private TourManager tourManager;

    public TicketService (TourManager tourManager)
    {
        this.setTourManager(tourManager);
    }

    public TourManager getTourManager ()
    {
        return this.tourManager;
    }

    public void setTourManager (TourManager tourManager)
    {
        if (tourManager == null)
        {
            throw new IllegalArgumentException("Tour manager cannot be null");
        }

        this.tourManager = tourManager;
    }

    public void sellTickets(String artistName, String venueName, LocalDate date, int amountOfTickets)
    {
        for (Concert concert : tourManager.getConcerts())
        {
            if (!concert.getArtist().getName().equals(artistName) || !concert.getVenue().getName().equals(venueName) || concert.getDate() != date)
            {
                throw new IllegalArgumentException("Concert doesn't exist");
            }
            else if (concert.hasOccurred() || (concert.getVenue().getMaxCapacity() + amountOfTickets) > concert.getVenue().getMaxCapacity())
            {
                throw new IllegalArgumentException("Concert has already occurred or your desired amount of tickets will exceed the max capacity of the venue");
            }
            else
            {
                int totalSoldTickets = concert.getAmountOfTicketsSold();
                totalSoldTickets +=  amountOfTickets;
            }
        }
    }

    public int getTotalRevenueInEuro(String artistName)
    {
        int total = 0;
        List<Concert> concertsOfArtist = new ArrayList<>();

        for (Concert concert : tourManager.getConcerts())
        {
            if (concert.getArtist().getName().equals(artistName))
            {
                concertsOfArtist.add(concert);
            }
        }

        for (Concert concert  : concertsOfArtist)
        {
            total += concert.getRevenueInEuro();
        }

        return total;
    }

    public boolean isSoldOut(int amountOfTickets, Concert concert)
    {
        for (Concert concert1 : tourManager.getConcerts())
        {
            if (concert.getAmountOfTicketsSold() == amountOfTickets)
            {
                return true;
            }
        }

        return false;
    }

    public void reserveTickets(int amountOfTickets, Concert concert)
    {
        for (Concert concert1 : tourManager.getConcerts())
        {
            if (concert == concert1)
            {
                int ticketsSold = concert.getAmountOfTicketsSold();
                ticketsSold += amountOfTickets;
            }
        }
    }

    public boolean isExisting(Concert concert)
    {
        for (Concert concert1 : tourManager.getConcerts())
        {
            if (concert == concert1)
            {
                return true;
            }
        }

        return false;
    }

}

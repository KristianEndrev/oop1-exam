package com.nhlstenden.caseontour;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TourManager
{
    private String name;
    private int maxAmountOfArtists;
    private List<Artist> artists;
    private List<Venue> venues;
    private List<Concert> concerts;

    public TourManager (String name, int maxAmountOfArtists)
    {
        this.setName(name);
        this.setMaxAmountOfArtists(maxAmountOfArtists);
        this.setArtists(new ArrayList<>());
        this.setVenues(new ArrayList<>());
        this.setConcerts(new ArrayList<>());
    }

    public String getName ()
    {
        return this.name;
    }

    public void setName (String name)
    {
        if (name == null || name.isBlank())
        {
            throw new IllegalArgumentException("name cannot be null or blank");
        }

        this.name = name;
    }

    public int getMaxAmountOfArtists ()
    {
        return this.maxAmountOfArtists;
    }

    public void setMaxAmountOfArtists (int maxAmountOfArtists)
    {
        if (maxAmountOfArtists < 0)
        {
            throw new IllegalArgumentException("Max number of artists cannot be a negative number");
        }

        this.maxAmountOfArtists = maxAmountOfArtists;
    }

    public List<Artist> getArtists ()
    {
        return new ArrayList<>(this.artists);
    }

    public void setArtists (List<Artist> artists)
    {
        if (artists == null)
        {
            throw new IllegalArgumentException("artists cannot be null or empty");
        }

        for (Artist artist : artists)
        {
            if (artist == null)
            {
                throw new IllegalArgumentException("artists cannot be null");
            }
        }

        this.artists = new ArrayList<>(artists);
    }

    public List<Venue> getVenues ()
    {
        return new ArrayList<>(this.venues);
    }

    public void setVenues (List<Venue> venues)
    {
        if (venues == null)
        {
            throw new IllegalArgumentException("venues cannot be null or empty");
        }

        for (Venue venue : venues)
        {
            if (venue == null)
            {
                throw new IllegalArgumentException("venues cannot be null");
            }
        }

        this.venues = new ArrayList<>(venues);
    }

    public List<Concert> getConcerts ()
    {
        return new ArrayList<>(this.concerts);
    }

    public void setConcerts (List<Concert> concerts)
    {
        if (concerts == null)
        {
            throw new IllegalArgumentException("concerts cannot be null or empty");
        }

        for (Concert concert : concerts)
        {
            if (concert == null)
            {
                throw new IllegalArgumentException("concerts cannot be null");
            }
        }

        this.concerts = new ArrayList<>(concerts);
    }

    public void addArtist(Artist artist)
    {
        if(getArtists().size() == getMaxAmountOfArtists())
        {
            throw new IllegalArgumentException("Maximum amount of artists has been reached");
        }

        artists.add(artist);
    }

    public void addVenue(Venue venue)
    {
        venues.add(venue);
    }

    public void addConcert(Concert concert)
    {
        concerts.add(concert);
    }

    public Concert getConcert(Artist artist, Venue venue, LocalDate date)
    {
        if (concerts.isEmpty())
        {
            return null;
        }

        List<Concert> validConcerts = new ArrayList<>();
        for (Concert concert : getConcertsByArtist(validConcerts, artist))
        {
            validConcerts.add(concert);
        }
        for (Concert concert : getConcertsByVenue(validConcerts, venue))
        {
            validConcerts.add(concert);
        }
        for (Concert concert : getConcertsByDate(validConcerts, date))
        {
            validConcerts.add(concert);
        }

        return validConcerts.get(0);
    }

    public Concert getConcert(String artistName, String venueName, LocalDate date)
    {
        if (concerts.isEmpty())
        {
            return null;
        }

        for (Concert concert : getConcerts())
        {
            if (concert.getArtist().getName().equals(artistName) && concert.getVenue().getName().equals(venueName) && concert.getDate() == date)
            {
                return concert;
            }
        }

        throw new IllegalArgumentException("There is no concert with this characteristics");
    }

    public List<Concert> getConcertsByArtist(List<Concert> concerts, Artist artist)
    {
        for (Concert concert : getConcerts())
        {
            if (artist == concert.getArtist())
            {
                concerts.add(concert);
            }
        }

        return concerts;
    }

    public List<Concert> getConcertsByDate(List<Concert> concerts, LocalDate date)
    {
        for (Concert concert : getConcerts())
        {
            if (concert.getDate() == date)
            {
                concerts.add(concert);
            }
        }

        return concerts;
    }

    public List<Concert> getConcertsByVenue(List<Concert> concerts, Venue venue)
    {
        for (Concert concert : getConcerts())
        {
            if (concert.getVenue() == venue)
            {
                concerts.add(concert);
            }
        }

        return concerts;
    }

    public void scheduleConcert(String artistName, String venueName, LocalDate date)
    {
        for (Artist artist  : artists)
        {
            if (!artist.getName().equals(artistName))
            {
                throw new IllegalArgumentException("Artist with this name doesnt exist");
            }
        }

        for (Venue venue : venues)
        {
            if (!venue.getName().equals(venueName))
            {
                throw new IllegalArgumentException("Venue with this name doesnt exist");
            }
        }

        Artist newArtist = new Artist(artistName, "");
        Venue newVenue = new Venue(venueName, "", 1);
        Concert newConcert = new Concert(newArtist, newVenue,date);
        concerts.add(newConcert);
    }

    public boolean hasShowOnDate(Artist artist, LocalDate date)
    {
        for (Concert concert : concerts)
        {
            if (concert.getArtist() == artist && concert.getDate() == date)
            {
                return true;
            }
        }

        return false;
    }

    public void removeCancelledConcerts()
    {
        for (Concert concert : getConcertsWithZeroTicketsSold())
        {
            concerts.remove(concert);
        }
    }

    public List<Concert> getConcertsInFuture(List<Concert> concerts)
    {
        for (Concert concert : getConcerts())
        {
            if (concert.getDate().isAfter(LocalDate.now()))
            {
                concerts.add(concert);
            }
        }

        return concerts;
    }

    public List<Concert> getConcertsWithZeroTicketsSold()
    {
        List<Concert> concertsWith0Tickets = new ArrayList<>();
        for (Concert concert : concerts)
        {
            if (concert.getAmountOfTicketsSold() == 0)
            {
                concertsWith0Tickets.add(concert);
            }
        }

        return concertsWith0Tickets;
    }

    public int getTotalRevenueInEuros()
    {
        if (concerts.isEmpty())
        {
            throw new IllegalArgumentException("There are no concerts found");
        }

        int total = 0;
        for (Concert concert : concerts)
        {
            total += concert.getRevenueInEuro();
        }

        return total;
    }
}

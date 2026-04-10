package com.nhlstenden.caseontour;

public class Ticket
{
    private String code;

    public Ticket (Concert concert)
    {
        this.setCode(concert.getArtist().getName() + "-" + concert.getVenue().getName() + "-" + concert.getDate());
    }

    public String getCode ()
    {
        return this.code;
    }

    public void setCode (String code)
    {
        if (code == null || code.isBlank())
        {
            throw new IllegalArgumentException("code cannot be null or blank");
        }

        this.code = code;
    }
}

package com.system.fligts;

import java.util.Objects;

public class Flight {
    private String from;
    private String destination;

    public Flight(String from, String destination) {
        this.from = from;
        this.destination = destination;
    }

    public String getFrom() {
        return from;
    }
    public String getDestination() {
        return destination;
    }

    @Override
    public String toString() {
        return "Flight [origin=" + from + ", destination=" + destination + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Flight flight = (Flight) o;
        return from.equals(flight.from) && destination.equals(flight.destination);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, destination);
    }
}

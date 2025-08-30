package com.system.fligts;

import java.util.HashMap;

public class RepositoryFlight implements ServiceRepositoryFlight {
    private HashMap<Integer, Flight> flights = new HashMap<>();

    public RepositoryFlight() {
        flights.put(1, new Flight("Poznan", "Gdansk"));
        flights.put(2, new Flight("Warszawa", "Krakow"));
        flights.put(3, new Flight("Wroclaw", "Berlin"));
        flights.put(4, new Flight("Krakow", "Londyn"));
        flights.put(5, new Flight("Gdansk", "Oslo"));
        flights.put(6, new Flight("Poznan", "Amsterdam"));
        flights.put(7, new Flight("Warszawa", "Nowy Jork"));
        flights.put(8, new Flight("Berlin", "Tokio"));
        flights.put(9, new Flight("Londyn", "Toronto"));
        flights.put(10, new Flight("Wroclaw", "Paryz"));
        flights.put(11, new Flight("Gdansk", "Krakow"));
        flights.put(12, new Flight("Krakow", "Warszawa"));
    }

    public HashMap<Integer, Flight> getFlights() {
        return flights;
    }
}

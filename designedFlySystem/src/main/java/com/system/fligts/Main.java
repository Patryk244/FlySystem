package com.system.fligts;

public class Main {
    public static void main(String[] args) {
        FinderFlights finderFlights = new FinderFlights();
        System.out.println("Find flights from City");
        finderFlights.findAllFlightsFromCity("Poznan").entrySet().stream().forEach(System.out::println);
        System.out.println("Find flights to City");
        finderFlights.findAllFlightsToCity("Londyn").entrySet().stream().forEach(System.out::println);
        System.out.println("Find flights by City");
        finderFlights.findAllFlightsByOtherCity("Gdansk", "Warszawa").entrySet().stream().forEach(System.out::println);
    }
}

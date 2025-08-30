package com.system.fligts;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FinderFlights implements ProvideAvailableFlights {

    @Override
    public HashMap<Integer, Flight> getFlightsAvailable() {
        HashMap<Integer, Flight> allFlights = new RepositoryFlight().getFlights();
        return allFlights;
    }

    public Map<Integer, Flight> findAllFlightsFromCity(String fromCity) {
        Map<Integer, Flight> flightsFromCity = getFlightsAvailable()
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue().getFrom().equals(fromCity))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));
        return flightsNotFound(flightsFromCity);
    }

    public Map<Integer, Flight> findAllFlightsToCity(String toCity) {
        Map<Integer, Flight> flightsToCity = getFlightsAvailable()
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue().getDestination().equals(toCity))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));
        return flightsNotFound(flightsToCity);
    }

    public Map<Integer, Flight> findAllFlightsFromCityToCity(String fromCity, String toCity) {
        Map<Integer, Flight> flightsToCity = getFlightsAvailable()
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue().getFrom().equals(fromCity) &&  entry.getValue().getDestination().equals(toCity))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));
        return flightsNotFound(flightsToCity);
    }

    public Map<Integer, Flight> findAllFlightsByOtherCity(String fromCity, String toCity) {
        Map<Integer, Flight> flightsFromCity = findAllFlightsFromCity(fromCity);
        Map<Integer, Flight> flightsToCity = findAllFlightsToCity(toCity);

        Map<Integer, Flight> result = flightsFromCity.entrySet().stream()
                .flatMap(entryFrom -> flightsToCity.entrySet().stream()
                        .filter(entryTo -> entryFrom.getValue().getDestination().equals(entryTo.getValue().getFrom()))
                        .flatMap(entryTo -> Stream.of(entryFrom, entryTo))
                )
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));

        return flightsNotFound(result);
    }



    private Map<Integer, Flight> flightsNotFound(Map<Integer, Flight> checkingFlights) {
        if (checkingFlights.isEmpty()) {
            System.out.println("No flights found");
            return new HashMap<>();
        } else {
            return checkingFlights;
        }
    }
}

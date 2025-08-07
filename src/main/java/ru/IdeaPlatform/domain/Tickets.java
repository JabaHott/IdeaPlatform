package ru.IdeaPlatform.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Tickets {
    @JsonProperty("tickets")
    private List<Ticket> tickets;

    public HashMap<String, Long> findMinFlightTime(String origin, String destination) {
        var fligts = findSuitableFlights(origin,destination);
        var cariers = fligts.stream()
                .map(ticket -> ticket.getCarrier())
                .distinct()
                .toList();
        HashMap<String, Long> map = new HashMap<>();
        for (var carrier : cariers) {
            fligts.stream()
                    .filter(ticket -> ticket.getCarrier().equals(carrier))
                    .map(Ticket::getFlightTime)
                    .min(Long::compare)
                    .ifPresent(duration -> map.put(carrier, duration));
        }
        return map;
    }

    public List<Ticket> findSuitableFlights(String origin, String destination) {
        return tickets.stream()
                .filter(ticket -> ticket.getOrigin().equals(origin))
                .filter(ticket -> ticket.getDestination().equals(destination))
                .toList();
    }

    public Integer countAvgCost(String origin, String destination) {
        var sum = findSuitableFlights(origin, destination).stream()
                .map(Ticket::getPrice)
                .reduce(Integer::sum)
                .get();
        return sum / findSuitableFlights(origin, destination).size();
    }

    public Integer countMedianCost(String origin, String destination) {
        var list = findSuitableFlights(origin, destination).stream()
                .map(Ticket::getPrice)
                .sorted()
                .toList();
        return list.size() % 2 == 0
                ? (list.get(list.size() / 2) + list.get(list.size() / 2 - 1)) / 2
                : list.get(list.size() / 2);
    }

    public Integer findSkewness(String origin, String destination) {
        return countAvgCost(origin, destination) - countMedianCost(origin, destination);
    }
}

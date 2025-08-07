package ru.IdeaPlatform.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;


/**
 * {
 *     "origin": "VVO",
 *     "origin_name": "Владивосток",
 *     "destination": "TLV",
 *     "destination_name": "Тель-Авив",
 *     "departure_date": "12.05.18",
 *     "departure_time": "16:20",
 *     "arrival_date": "12.05.18",
 *     "arrival_time": "22:10",
 *     "carrier": "TK",
 *     "stops": 3,
 *     "price": 12400
 *   }
 */
@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Ticket {
//    @JsonProperty("origin")
    private String origin;
    @JsonProperty("origin_name")
    private String originName;
//    @JsonProperty("destination")
    private String destination;
    @JsonProperty("destination_name")
    private String destinationName;
    @JsonProperty("departure_date")
    private String departureDate;
    @JsonProperty("departure_time")
    private String departureTime;
    @JsonProperty("arrival_date")
    private String arrivalDate;
    @JsonProperty("arrival_time")
    private String arrivalTime;
//    @JsonProperty("carrier")
    private String carrier;
//    @JsonProperty("stops")
    private Integer stops;
//    @JsonProperty("price")
    private Integer price;

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getOriginName() {
        return originName;
    }

    public void setOriginName(String originName) {
        this.originName = originName;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDestinationName() {
        return destinationName;
    }

    public void setDestinationName(String destinationName) {
        this.destinationName = destinationName;
    }

    public String getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(String departureDate) {
        this.departureDate = departureDate;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(String arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public String getCarrier() {
        return carrier;
    }

    public void setCarrier(String carrier) {
        this.carrier = carrier;
    }

    public Integer getStops() {
        return stops;
    }

    public void setStops(Integer stops) {
        this.stops = stops;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public long getFlightTime() {
        LocalDateTime departureDateTime = combineDateAndTime(departureDate, departureTime);
        LocalDateTime arrivalDateTime = combineDateAndTime(arrivalDate, arrivalTime);
        long minutes = departureDateTime.until(arrivalDateTime, java.time.temporal.ChronoUnit.MINUTES);
        return minutes;
    }

    private static LocalDateTime combineDateAndTime(String date, String time) {
        // Определяем формат даты и времени
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");
        // Объединяем дату и время в одну строку
        String dateTimeString = date + " " + time;
        if (time.length() == 4) {
            dateTimeString = date + " 0" + time; // Например, "6:10" станет "06:10"
        }
        try {
            // Парсим строку в LocalDateTime
            return LocalDateTime.parse(dateTimeString, formatter);
        } catch (DateTimeParseException e) {
            System.err.println("Ошибка парсинга даты и времени: " + e.getMessage());
            return null; // Или выбросьте исключение, если это необходимо
        }
    }


    public int compareTo(Ticket ticket) {
        if (this.getFlightTime() < ticket.getFlightTime()) {
            return -1;
        }
        return 1;
    }
}

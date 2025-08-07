package ru.IdeaPlatform;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.IdeaPlatform.domain.Tickets;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        var tickets = readJson("tickets.json");
        var minFlightTime = tickets.findMinFlightTime("VVO", "TLV");
        print(minFlightTime);
        calculateSkewness(tickets);
    }

    public static Tickets readJson(String path) {
        ObjectMapper objectMapper = new ObjectMapper();
        try (InputStream inputStream = JsonParser.class.getClassLoader().getResourceAsStream(path)) {
            if (inputStream == null) {
                throw new FileNotFoundException("Файл не найден: tickets.json");
            }
            Tickets tickets = objectMapper.readValue(inputStream, Tickets.class);
            return tickets;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void print(HashMap<String, Long> map) {
        for (var entry : map.entrySet()) {
            System.out.println("Carier: " + entry.getKey() + " time (mins):" + entry.getValue());
        }
    }

    public static void calculateSkewness(Tickets tickets) {
        System.out.println("Skewness: " + tickets.findSkewness("VVO", "TLV"));
    }
}
package com.example.szunetnapok;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Objects;
import java.util.Scanner;
import javax.xml.parsers.*;

import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import org.json.*;

public class SzunetNapokApiClient {
    public static String baseUrlStr = "https://szunetnapok.hu/api";

    public static String getApiKey() throws FileNotFoundException {
        Scanner fs = new Scanner (new FileReader("szunetnapok-api.key"));
        return fs.nextLine();
    }

    public static YearHolidays getYear(int year) throws IOException, InterruptedException {
        YearHolidays result = new YearHolidays(year, new ArrayList<>());

        String apiKey = getApiKey();

        String method = "GET";
        String endpoint = baseUrlStr + "/" + apiKey + "/" + year + "/json";

        HttpClient http = HttpClient.newBuilder().build();
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(endpoint))
                .GET()
                .build();
        HttpResponse<String> res = http.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println(res.statusCode());
        System.out.println(res.body());

        String json = res.body();
        JSONObject jsonObject = new JSONObject(json);
        JSONArray daysArr = jsonObject.getJSONArray("days");
        for (int i = 0; i < daysArr.length(); i++) {
            JSONObject dayObj = daysArr.getJSONObject(i);
            LocalDate date = LocalDate.parse(dayObj.get("date").toString());
            String name = dayObj.getString("name");
            int type = Integer.parseInt(dayObj.getString("type"));
            int weekday = Integer.parseInt(dayObj.getString("weekday"));
            HolidayDay holidayDay = new HolidayDay(date, name, type, weekday);
            result.days.add(holidayDay);

        }

        return null; //TODO
    }

    public static YearHolidays getYear() throws IOException, InterruptedException, ParserConfigurationException, SAXException {
        return SzunetNapokApiClient.getYear(new Date().getYear());
    }
}

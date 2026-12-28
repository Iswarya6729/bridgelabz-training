package com.capgemini.training.datetime.day8;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class TimeZoneDisplay {
    public static ZonedDateTime[] getTimes(Instant instant) {
        ZoneId gmt = ZoneId.of("GMT");
        ZoneId ist = ZoneId.of("Asia/Kolkata");
        // PST is standard time (UTC-08:00), not summer daylight time.
        ZoneId pst = ZoneId.of("-08:00");
        return new ZonedDateTime[]{
            instant.atZone(gmt), instant.atZone(ist), instant.atZone(pst)
        };
    }

    public static void displayTimes(ZonedDateTime[] times) {
        String[] labels = {"GMT", "IST", "PST"};
        DateTimeFormatter format = DateTimeFormatter.ofPattern(
                "yyyy-MM-dd HH:mm:ss XXX", Locale.ENGLISH);
        for (int i = 0; i < times.length; i++) {
            System.out.println(labels[i] + ": " + times[i].format(format));
        }
    }

    public static void main(String[] args) {
        // Use the same instant for all three time zones.
        Instant now = Instant.now();
        ZonedDateTime[] times = getTimes(now);
        displayTimes(times);
    }
}

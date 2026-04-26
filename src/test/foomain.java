package test;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

public class foomain {

    public static void main(String[] args) {
        String isoDateTime = "2023-03-19T00:30:00+01:00";
        OffsetDateTime offsetDateTime = OffsetDateTime.parse(isoDateTime);
        LocalDate localDate = offsetDateTime.toLocalDate();
        String dateString = localDate.format(DateTimeFormatter.ISO_LOCAL_DATE);
        System.out.println(dateString);
    }
}

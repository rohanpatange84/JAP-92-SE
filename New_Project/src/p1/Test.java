package p1;

import java.time.*;

class Test {
    public static void main(String[] args) {

        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDateTime dt = LocalDateTime.now();

        System.out.println(date);
        System.out.println(time);
        System.out.println(dt);
    }
}
import java.time.*;
import java.time.format.DateTimeFormatter;

public class DateTimeExercise {

    public static void main(String[] args) {

        // Exercise 1
        LocalDate today = LocalDate.now();
        System.out.println(today);

        // Exercise 2
        DateTimeFormatter f1 = DateTimeFormatter.ofPattern("EEEE d MMMM");
        System.out.println(today.format(f1));

        // Exercise 3
        LocalDate monday = LocalDate.now().with(DayOfWeek.MONDAY).minusWeeks(1);

        for(int i = 0; i < 7; i++){
            System.out.println(monday.plusDays(i));
        }

        // Exercise 4
        LocalDate date = LocalDate.parse("2020-05-10");
        System.out.println(date);

        // Exercise 5
        LocalDate birthday = LocalDate.of(1986,10,6);
        System.out.println(birthday.getDayOfWeek());

        // Exercise 6
        LocalDate future = LocalDate.now().plusYears(10).minusMonths(10);
        System.out.println(future.getMonth());

        // Exercise 7
        Period p = Period.between(birthday,future);
        System.out.println(p.getYears() + " years");
        System.out.println(p.getMonths() + " months");
        System.out.println(p.getDays() + " days");

        // Exercise 8
        Period p2 = Period.of(4,7,29);
        LocalDate newDate = LocalDate.now().plus(p2);
        System.out.println(newDate);

        // Exercise 9
        LocalTime time = LocalTime.now();
        System.out.println(time);

        // Exercise 10
        System.out.println(time.getNano());

        // Exercise 11
        LocalTime t2 = LocalTime.parse("10:15:30");
        System.out.println(t2);

        // Exercise 12
        DateTimeFormatter f2 = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println(LocalTime.now().format(f2));

        // Exercise 13
        LocalDateTime dt = LocalDateTime.of(2018,4,5,10,0);
        System.out.println(dt);

        // Exercise 14
        DateTimeFormatter f3 = DateTimeFormatter.ofPattern("EEEE d MMMM HH:mm");
        System.out.println(dt.format(f3));

        // Exercise 15
        LocalDate d = LocalDate.now();
        LocalTime t = LocalTime.now();
        LocalDateTime combined = LocalDateTime.of(d,t);
        System.out.println(combined);

        // Exercise 16
        LocalDateTime dt2 = LocalDateTime.now();
        System.out.println(dt2.toLocalDate());
        System.out.println(dt2.toLocalTime());

    }
}
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class WorldCupSchedule {
    public static void main(String[] args) {
        LocalDate finalMatchDate = LocalDate.of(2026,12,25);
        LocalDate today = LocalDate.now();

        Period daysUntilFinalMatch = Period.between(today, finalMatchDate);
        System.out.println("Days Until Final Match: "+daysUntilFinalMatch);

        LocalDateTime kickOff = LocalDateTime.of(2026,12,25,1,15);
        LocalDateTime fullTime =  LocalDateTime.of(2026,12,25,2,0);
        Duration dur= Duration.between(kickOff,fullTime);
        System.out.println("Duration: "+dur);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println(kickOff.format(formatter));
        System.out.println("Match length: "+dur.toHours()+ "Match length: "+dur.toMinutes()+ "Match length: "+dur.toSeconds());

    }
}

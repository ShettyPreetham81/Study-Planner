import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PriorityCalculator {
    public static long daysLeft(StudyTask t) {
        return ChronoUnit.DAYS.between(LocalDate.now(), t.getDueDate());
    }
    public static double hoursPerDay(StudyTask t) {
        return t.getSubject().getRemainingHours() / Math.max(1, daysLeft(t));
    }
    public static double baseScore(StudyTask t) {
        return t.getSubject().getDifficulty() * hoursPerDay(t);
    }
}

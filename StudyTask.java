import java.time.LocalDate;

public abstract class StudyTask {
    private final Subject subject;
    private LocalDate dueDate;

    protected StudyTask(Subject subject, LocalDate dueDate) {
        this.subject = subject;
        this.dueDate = dueDate;
    }
    public Subject getSubject() { return subject; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate d) { dueDate = d; }

    public double getPriority() { return PriorityCalculator.baseScore(this); }
    public abstract String getType();

    @Override
    public String toString() {
        return String.format("%s [%s] due %s | %d days | %.1f h left | %.2f h/day | priority %.1f",
                subject.getName(), getType(), dueDate, PriorityCalculator.daysLeft(this),
                subject.getRemainingHours(), PriorityCalculator.hoursPerDay(this), getPriority());
    }
}

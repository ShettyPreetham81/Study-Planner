import java.util.ArrayList;
import java.util.List;

public class StudyPlan {
    private final List<StudyTask> tasks = new ArrayList<>();

    public void add(StudyTask t) { tasks.add(t); }
    public void remove(StudyTask t) { tasks.remove(t); }
    public List<StudyTask> all() { return tasks; }

    public List<StudyTask> search(String text) {
        List<StudyTask> found = new ArrayList<>(tasks);
        found.removeIf(t -> !t.getSubject().getName().toLowerCase().contains(text.toLowerCase()));
        return found;
    }
    /** Unfinished, not overdue, highest priority first. */
    public List<StudyTask> byPriority() {
        List<StudyTask> list = new ArrayList<>(tasks);
        list.removeIf(t -> t.getSubject().getRemainingHours() == 0 || PriorityCalculator.daysLeft(t) < 0);
        list.sort((a, b) -> Double.compare(b.getPriority(), a.getPriority()));
        return list;
    }
    public String dailyPlan(double available) {
    StringBuffer plan = new StringBuffer("\n--- Today's study plan ---\n");
    List<StudyTask> list = byPriority();
    double needed = 0;
    for (StudyTask t : list) needed += PriorityCalculator.hoursPerDay(t);

    double free = available;
    double spare = Math.max(0, available - needed);
    for (StudyTask t : list) {
        double want = PriorityCalculator.hoursPerDay(t);
        double base = Math.min(want, free);
        double extra = Math.min(spare, t.getSubject().getRemainingHours() - base);
        free -= base;
        spare -= extra;
        plan.append(String.format("%-20s %.2f h (minimum %.2f h)%n",
                t.getSubject().getName(), base + extra, want));
    }
    if (list.isEmpty()) plan.append("Nothing pending.\n");
    else if (needed > available)
        plan.append(String.format("Warning: you are short by %.2f h today.%n", needed - available));
    return plan.toString();
}
}

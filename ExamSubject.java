import java.time.LocalDate;

public class ExamSubject extends StudyTask {
    public ExamSubject(Subject s, LocalDate d) { super(s, d); }
    @Override public double getPriority() { return super.getPriority() * 1.5; }
    @Override public String getType() { return "Exam"; }
}

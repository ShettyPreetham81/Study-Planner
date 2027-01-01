import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final StudyPlan plan = new StudyPlan();

    public static void main(String[] args) {
        System.out.println();
        System.out.println("This is a Small Java application developed by Spandana , Ramnath , Thanmaya , Pratheeksha , Preetham. Its a simple application which stores data about n number of subjects and their dificculty level along with exam dates. The application prioritises subjects based on their difficulty level and priority");
        while (true) {
            System.out.println("\n");
            System.out.println("****Study Plan Utility*****");
            System.out.println("\n1.Add  \t\t|\t2.View  \t|\t3.Search  \n4.Update  \t|\t5.Delete  \t|\t6.Log hours  \n7.Priority  \t|\t8.Daily plan  \t|\t0.Exit\n");
            switch (ask("Enter Your Choice: ")) {
                case "1" -> add();
                case "2" -> show(plan.all());
                case "3" -> show(plan.search(ask("Search: ")));
                case "4" -> update();
                case "5" -> { StudyTask t = pick(); if (t != null) plan.remove(t); System.out.println("Successfully Removed Subject");}
                case "6" -> { StudyTask t = pick(); if (t != null) t.getSubject().logHours(number("Hours studied: ", 0, 24)); }
                case "7" -> show(plan.byPriority());
                case "8" -> System.out.println(plan.dailyPlan(number("Hours available today: ", 0, 24)));
                case "0" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
    private static void add() {
        String name = ask("Subject name: ");
        if (name.isEmpty()) { System.out.println("Name is required."); return; }
        Subject s = new Subject(name, (int) number("Difficulty (1-5): ", 1, 5), number("Estimated hours: ", 0.5, 1000));
        LocalDate d = date();
        plan.add(new ExamSubject(s, d));
        System.out.println("Subject Added Successfully");
    }
    private static void update() {
        StudyTask t = pick();
        if (t == null) return;
        t.getSubject().setDifficulty((int) number("New difficulty (1-5): ", 1, 5));
        t.getSubject().setEstimatedHours(number("New estimated hours: ", 0.5, 1000));
        t.setDueDate(date());
        System.out.println("Updated Sucessfully");
    }
    private static StudyTask pick() {
        show(plan.all());
        if (plan.all().isEmpty()) return null;
        return plan.all().get((int) number("Number: ", 1, plan.all().size()) - 1);
    }
    private static void show(List<StudyTask> list) {
        if (list.isEmpty()) System.out.println("No records.");
        for (int i = 0; i < list.size(); i++) System.out.println((i + 1) + ". " + list.get(i));
    }
    private static String ask(String prompt) {
        System.out.print(prompt);
        if (!in.hasNextLine()) System.exit(0);
        return in.nextLine().trim();
    }
    private static double number(String prompt, double min, double max) {
        while (true) {
            try {
                double v = Double.parseDouble(ask(prompt));
                if (v >= min && v <= max) return v;
            } catch (NumberFormatException e) { /* ask again */ }
            System.out.println("Enter a number from " + min + " to " + max);
        }
    }
    private static LocalDate date() {
        while (true) {
            try {
                LocalDate d = LocalDate.parse(ask("Exam date (YYYY-MM-DD): "));
                if (!d.isBefore(LocalDate.now())) return d;
                System.out.println("Date cannot be in the past.");
            } catch (DateTimeParseException e) { System.out.println("Invalid date."); }
        }
    }
}

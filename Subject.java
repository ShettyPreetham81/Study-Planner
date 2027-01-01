public class Subject {
    private final String name;
    private int difficulty;          // 1 (easy) to 5 (hard)
    private double estimatedHours, completedHours;

    public Subject(String name, int difficulty, double estimatedHours) {
        this.name = name;
        this.difficulty = difficulty;
        this.estimatedHours = estimatedHours;
    }
    public String getName() { return name; }
    public int getDifficulty() { return difficulty; }
    public double getRemainingHours() { return Math.max(0, estimatedHours - completedHours); }
    public void setDifficulty(int d) { difficulty = d; }
    public void setEstimatedHours(double h) { estimatedHours = h; }
    public void logHours(double h) { completedHours += h; }
}

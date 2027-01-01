import java.util.ArrayList;

class StudyPlan {

    public static StringBuffer createPlan(
            ArrayList<Subject> subjects, double availableHours) {

        StringBuffer plan = new StringBuffer();

        double remaining = availableHours;

        plan.append("\\n========== DAILY STUDY PLAN ==========\\n");

        for (Subject s : subjects) {

            double required = s.getRequiredDailyHours();
            double allocated = Math.min(required, remaining);

            plan.append("\\nSubject: " + s.getName());
            plan.append("\\nCategory: " + s.getCategory());

            plan.append("\\nRequired Hours: " +
                    String.format("%.2f", required));

            plan.append("\\nAllocated Hours: " +
                    String.format("%.2f", allocated));

            plan.append("\\n-----------------------------------\\n");

            remaining = remaining - allocated;
        }

        plan.append("\\nRemaining Available Hours: " +
                String.format("%.2f", remaining));

        plan.append("\\n====================================");

        return plan;
    }
}

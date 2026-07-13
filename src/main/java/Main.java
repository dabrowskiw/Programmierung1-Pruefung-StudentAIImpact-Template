public class Main {
    static void main() {
        for(int aiCutoff = 1; aiCutoff < 20; aiCutoff++) {
            StudentList fullList = new StudentList("data/ai_student_impact.csv");
            StudentList overAIcutoff = fullList.getListWithAIHours(aiCutoff, false);
            StudentList underAIcutoff = fullList.getListWithAIHours(aiCutoff, true);
            double overCutoffGPAdifference = overAIcutoff.getAverageGPAChange();
            double underCutoffGPAdifference = underAIcutoff.getAverageGPAChange();
            System.out.println("AI cutoff: " + aiCutoff);
            System.out.println("  AI hours higher GPA difference (" + overAIcutoff.getNumStudents() + " students): " + overCutoffGPAdifference);
            System.out.println("  AI hours lower GPA difference (" + underAIcutoff.getNumStudents() + " students): " + underCutoffGPAdifference);
            System.out.println("  -> Difference between over and under cutoff: " + (overCutoffGPAdifference-underCutoffGPAdifference));
        }
    }
}

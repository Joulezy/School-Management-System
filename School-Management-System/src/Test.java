public class Test {

    public static void main(String[] args) {

        Grades grade = new Grades("CC101", "Introduction to Computing");

        grade.setPrelim(85.0);
        grade.setMidterm(90.0);
        grade.setSemiFinal(88.0);
        grade.setFinalGrade(92.0);

        System.out.println("Midterm Average: " + grade.getMidtermAverage());
        System.out.println("Final Average: " + grade.getFinalAverage());
        System.out.println("Overall Grade: " + grade.getOverallGrade());
    }
}
public class SecondExercise {


    public static void executionExercise() {

        Application first = new Application(50, "Yamaha");
        Application second = new Application(100, "Kawasaki");

        System.out.println(first.getApplicantName() + ": " + first.getScore() + " - " + (first.isPassed() ? "Passed" : "Failed"));
        System.out.println(second.getApplicantName() + ": " + second.getScore() + " - " + (second.isPassed() ? "Passed" : "Failed"));


    }

}

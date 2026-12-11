import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Application first = new Application(50, "Yamaha");
        Application second = new Application(100, "Kawasaki");

        System.out.println(first.getApplicantName() + ": " + first.getScore() + " - " + (first.isPassed() ? "Passed" : "Failed"));
        System.out.println(second.getApplicantName() + ": " + second.getScore() + " - " + (second.isPassed() ? "Passed" : "Failed"));


    }

    public static void firstExerciseExecution() {
        int[] scores = {72, 95, 81, 64, 100, 55};

        //execution
        printScores(scores);
        findMaxNumber(scores);

        var mediumVal = calculateAverage(scores);
        printStatus(mediumVal);
    }

    public static void printScores(int[] scores) {
        System.out.println("Ответ задания вывести каждую оценку:");
        for (int i = 0; i < scores.length; i++) {
            System.out.println("Score: " + scores[i]);
        }
    }

    public static void findMaxNumber(int[] scores) {
        int maxNum = scores[0];
        for (int i = 0; i < scores.length; i++) {

            maxNum = Math.max(maxNum, scores[i]);

        }
        System.out.println("Ответ задания найти и вывести максимальную = " + maxNum);
    }

    public static double calculateAverage(int[] scores) {
        return Arrays.stream(scores).average().orElse(0.0);
    }

    public static void printStatus(double num) {
        System.out.println("Среднее значение = " + num + (num >= 70 ? " -Passed" : " -Failed"));
    }


}
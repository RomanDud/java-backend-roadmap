import java.util.List;

public final class ThirdExercise {
    private ThirdExercise() {
    }

    public static void exerciseExecutor(List<Application> applicationList) {
        printApplications(applicationList);
        var passedApplication = countPassedApplications(applicationList);

        System.out.println("Passed applications are: " + passedApplication);
    }

    public static void printApplications(List<Application> applicationList) {
        for (var app : applicationList) {
            System.out.println(app.getApplicantName() + ": " + app.getScore() + " - " + (app.isPassed() ? "Passed" : "Failed"));
        }
    }

    public static long countPassedApplications(List<Application> applications) {
        long counter = 0;
        for (var app : applications) {
            if (app.isPassed()) {
                counter++;
            }
        }
        return counter;

    }
}
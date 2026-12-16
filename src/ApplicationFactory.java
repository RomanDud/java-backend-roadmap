import java.util.List;

public final class ApplicationFactory {

    private ApplicationFactory() {

    }

    public static List<Application> createSampleApplications() {
        return List.of(new Application(14, "Subaru"),
                new Application(154, "Honda"),
                new Application(70, "Toyota"),
                new Application(55, "Skoda"));
    }

}

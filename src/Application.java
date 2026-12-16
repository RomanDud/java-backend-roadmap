public class Application {
    private final String applicantName;
    private final int score;

    public Application(int score, String applicantName) {
        this.score = score;
        this.applicantName = applicantName;
    }


    public String getApplicantName() {
        return applicantName;
    }

    public int getScore() {
        return score;
    }

    public boolean isPassed() {
        return score >= 70;
    }

}

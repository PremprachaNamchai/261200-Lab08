public class StudentGrades {
    public static double calculateAverage(int[] scores) {
        if (scores == null) {
            throw new IllegalArgumentException("Error: Scores array cannot be null.");
        }

        if (scores.length == 0) {
            throw new IllegalArgumentException("Error: Scores array cannot be empty.");
        }

        for (int score : scores) {
            if (score < 0) {
                throw new IllegalArgumentException("Error: Score cannot be negative.");
            }
            if (score > 100) {
                throw new IllegalArgumentException("Error: Score cannot be greater than 100.");
            }
        }

        double sum = 0;
        for (int score : scores) {
            sum += score;
        }
        double average = sum / scores.length;

        if (average < 40) {
            throw new FailedSignificantlyException(
                    "Student average is " + average + ", which is a significant failure."
            );
        }

        return average;
    }
}

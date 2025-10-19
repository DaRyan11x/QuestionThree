import java.util.Scanner;

public class StudentGradingSystemV2 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int[] gradeCounts = new int[9];

            int studentCount = 0;
            while (studentCount < 5) {
                System.out.print("Enter student's score out of 100: ");
                int score = scanner.nextInt();

                if (score >= 0 && score <= 100) {
                    String grade = determineGrade(score);
                    String remark = determineRemark(grade);
                    System.out.println("Score: " + score);
                    System.out.println("Grade: " + grade);
                    System.out.println("Remark: " + remark);

                    // Increment grade count
                    gradeCounts[Integer.parseInt(grade) - 1]++;
                    studentCount++;
                } else {
                    System.out.println("Invalid score. Please enter a score between 0 and 100.");
                }
            }

            // Display summary
            System.out.println("\nSummary:");
            for (int i = 0; i < 9; i++) {
                System.out.println("Grade " + (i + 1) + ": " + gradeCounts[i] + " student(s)");
            }
        } catch (NumberFormatException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    private static String determineGrade(int score) {
        if (score >= 80 && score <= 100) return "1";
        else if (score >= 75 && score <= 79) return "2";
        else if (score >= 66 && score <= 74) return "3";
        else if (score >= 60 && score <= 65) return "4";
        else if (score >= 50 && score <= 59) return "5";
        else if (score >= 45 && score <= 49) return "6";
        else if (score >= 35 && score <= 44) return "7";
        else if (score >= 30 && score <= 34) return "8";
        else if (score >= 0 && score <= 29) return "9";
        else return "Invalid score";
    }

    private static String determineRemark(String grade) {
        switch (grade) {
            case "1":
            case "2":
                return "Distinction";
            case "3":
            case "4":
            case "5":
            case "6":
                return "Credit";
            case "7":
            case "8":
                return "Pass";
            default:
                return "Fail";
        }
    }
}


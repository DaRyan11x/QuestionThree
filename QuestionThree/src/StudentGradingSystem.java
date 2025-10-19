import java.util.Scanner;

public class StudentGradingSystem {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.print("Enter student's score out of 100: ");
            int score = scanner.nextInt();

            String grade = determineGrade(score);
            String remark = determineRemark(grade);

            System.out.println("Score: " + score);
            System.out.println("Grade: " + grade);
            System.out.println("Remark: " + remark);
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
        else return "9";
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

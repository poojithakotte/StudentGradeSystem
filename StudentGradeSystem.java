import java.util.Scanner;

class Student {
    String name;
    int[] marks = new int[3];

    public void inputDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        name = sc.nextLine();

        System.out.println("Enter marks for 3 subjects:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }
    }

    public double calculateAverage() {
        int sum = 0;

        for (int mark : marks) {
            sum += mark;
        }

        return sum / 3.0;
    }

    public String getGrade(double avg) {
        if (avg >= 90)
            return "A";
        else if (avg >= 75)
            return "B";
        else if (avg >= 50)
            return "C";
        else
            return "Fail";
    }

    public void displayReport() {
        double average = calculateAverage();

        System.out.println("\n===== STUDENT REPORT =====");
        System.out.println("Name: " + name);
        System.out.println("Average Marks: " + average);
        System.out.println("Grade: " + getGrade(average));
    }
}

public class StudentGradeSystem {
    public static void main(String[] args) {

        Student student = new Student();

        student.inputDetails();
        student.displayReport();
    }
}
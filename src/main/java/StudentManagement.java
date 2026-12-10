public class StudentManagement {

    public static String getStudentResult(int marks) {
        if (marks >= 50) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    public static void main(String[] args) {
        String studentName = "Arun";
        int registerNumber = 101;
        int marks = 75;

        System.out.println("STUDENT MANAGEMENT SYSTEM");
        System.out.println("-------------------------");
        System.out.println("Student Name: " + studentName);
        System.out.println("Register Number: " + registerNumber);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + getStudentResult(marks));
    }
}

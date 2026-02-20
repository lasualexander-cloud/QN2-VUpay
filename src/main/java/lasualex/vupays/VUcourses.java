package lasualex.vupays;
import java.util.Scanner;

public class VUcourses {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String moduleCode;
        String courseName = "";
        int tuition = 0;

        System.out.println("===== Welcome to VUPay System =====");
        System.out.print("Enter Module Code: ");
        moduleCode = input.nextLine().toUpperCase();

        if (moduleCode.equals("BSF")) {

            courseName = "BSc. Software Engineering";
            tuition = 900000;

        } else if (moduleCode.equals("BIT")) {

            courseName = "BSc. Information Technology";
            tuition = 750000;

        } else if (moduleCode.equals("BCS")) {

            courseName = "BSc. Computer Science";
            tuition = 800000;

        } else if (moduleCode.equals("BCE")) {

            courseName = "BSc. Computer Engineering";
            tuition = 950000;

        } else {

            System.out.println("Wrong Module Code details");
            return;
        }

        System.out.println("\n===== Course Details =====");
        System.out.println("Module Code: " + moduleCode);
        System.out.println("Course Name: " + courseName);
        System.out.println("Tuition Fee: UGX " + tuition);

        input.close();
    }
}
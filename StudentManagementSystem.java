import java.util.Scanner;;


public class StudentManagementSystem {
        public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Full Name: ");
        String name = input.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(input.nextLine());

        System.out.print("Enter County: ");
        String county = input.nextLine();

        System.out.print("Enter Registration Number: ");
        String regNumber = input.nextLine();

        System.out.print("Enter Course: ");
        String course = input.nextLine();

        System.out.print("Enter Year of Study: ");
        int year = Integer.parseInt(input.nextLine());

        // Create Student object
        Studen student = new Studen(
            name, age, county, regNumber, course, year
        );

        // Display student details
        student.displayDetails();

        input.close();
    }
}

public class Studen extends Person {
    
    String registrationNumber;
    String course;
    int yearOfStudy;

    // Child constructor
    Studen(String fullName, int age, String county,
            String registrationNumber, String course, int yearOfStudy) {

        super(fullName, age, county);

        this.registrationNumber = registrationNumber;
        this.course = course;
        this.yearOfStudy = yearOfStudy;
    }

    // Display method
    void displayDetails() {

        System.out.println("\n===== STUDENT DETAILS =====");
        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("County: " + county);
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Course: " + course);
        System.out.println("Year of Study: " + yearOfStudy);
    }

    
    
}

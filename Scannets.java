import java.util.Scanner;

public class Scannets {
    public static void main(String[] args) {
        Scanner x=new Scanner(System.in);
        Manager score=new Manager();

        System.out.println("Enter Full name:");
        score.Fullname=x.nextLine();
        System.out.println("Enter Age:");
        score.Age=x.nextInt();
        x.nextLine();
        System.out.println("Enter County:");
        score.County=x.nextLine();
    
        System.out.println("Enter Employee ID:");
        score.EmployeeID=x.nextLine();
        System.out.println("Enter Department:");
        score.Department=x.nextLine();
        System.out.println("Enter Monthly Salary:");
        score.MonthlySalary=x.nextInt();
        
        score.get();
        score.elijah();
        
    
    


        
    }
    
}

import java.util.Scanner;;

public class keys {
    public static void main(String[] args) {
        Scanner x=new Scanner(System.in);
        System.out.println("Enter the price:");
        int Price=x.nextInt();
        x.nextLine();
        System.out.println("Enter Product Name:");
        String ProductName=x.nextLine();

        wordKey d= new wordKey(Price , ProductName);
        System.out.println("Price:"+d.Price);
        System.out.println("Product Name:"+d.ProductName);

    }
    
}

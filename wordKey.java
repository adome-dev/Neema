/**
 * wordKey
 */
public class wordKey {
    
    int Price;
    String ProductName;
    public wordKey(int  Price ,String ProductName){
        this.Price=Price;
        this.ProductName=ProductName;

    }
    public static void main(String[] args) {
        wordKey s1=new wordKey(800,"Tomatoes");
        wordKey s2=new wordKey(5000 , "Fridge");

        System.out.println(s1.Price);
        System.out.println(s1.ProductName);
        System.out.println(s2.Price);
        System.out.println(s2.ProductName);
    }
}
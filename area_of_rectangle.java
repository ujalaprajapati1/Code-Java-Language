import java.util.Scanner;
public class area_of_rectangle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int l,b;

        //INPUT VALUE
        System.out.print("Enter Leangth of ractangle : ");
        l = sc.nextInt();

        System.out.print("Enter Wedth of ractangle: ");
        b = sc.nextInt();
        
        // Process

        int area = l*b;
        System.out.println("Area of Ractange is "+area);

        sc.close();
        
    }
}

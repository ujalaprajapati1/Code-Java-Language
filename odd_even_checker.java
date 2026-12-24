import java.util.Scanner;
public class odd_even_checker {
    public static void main(String[] args){
        System.out.println("Check Even or Odd");
        int num;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        num = sc.nextInt();
        if(num % 2 == 0){
            System.out.println(num + " is an Even number.");
        }
        else{
            System.out.println(num + " is an Odd number.");
        }

    }
}

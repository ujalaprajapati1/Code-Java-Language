//Check whether a number is positive, negative, or zero
import java.util.Scanner;

public class check_sign_of_num {
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int number;

        System.out.print("Enter your number : ");
        number = sc.nextInt();

        if(number>0){
            System.out.println("This number is positive "+number);
        }else if(number<0){
            System.out.println("This number is negative - " +number);
        }else{
            System.out.println("this number is Zero - "+number);
        }

        sc.close();
    }  
}

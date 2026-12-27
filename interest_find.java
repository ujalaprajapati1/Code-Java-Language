//Find the Simple Interest
import  java.util.Scanner;

public class interest_find {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double  time, rate, principle, interest;
        System.out.print("Enter Amount of Principle: ");
        principle = sc.nextDouble();
        
        System.out.print("Enter the rate of interest (in %) : ");
        rate = sc.nextDouble();

        System.out.print("Enter time in year: ");
        time = sc.nextDouble();

        //calculation

        interest = (time*principle*rate)/100;

        System.out.println("Total interest will be "+interest);

        sc.close();
    }
    
}

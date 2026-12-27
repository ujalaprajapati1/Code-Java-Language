import java.util.Scanner;
public class check_leap_year{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Hello Ujala!");
        int year;

        System.out.print("Enter The Year : ");
        year = sc.nextInt();

        System.out.println("The Year is "+year);    

        if((year%400 == 0) || (year %4 == 0 && year % 100 != 0)){
            System.out.println(year + " is leap year.");
        } else {
            System.out.println(year + " is not leap year");
        }

        sc.close();

    }
}
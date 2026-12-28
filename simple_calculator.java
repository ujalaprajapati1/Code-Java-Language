import java.util.Scanner;
public class simple_calculator {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("This is a Calculator Program Using Switch Case");
        double a,b;
        char op;
        System.out.print("Enter 1st Number: ");
        a = sc.nextDouble(); 
        
        System.out.print("Enter operator: ");
        op = sc.next().charAt(0);

        System.out.print("Enter Your 2nd number : ");
        b = sc.nextDouble();

        // Process
        switch (op){
            case '+':
                System.out.println("Addition = " + (a+b));
                break;
            case '-':
                System.out.println("Substraction = "+ (a-b));
                break;
            case '*':
                System.out.println("Multiplication = "+ (a*b));
                break;

            case '/':
                System.out.println("Division = "+ (a/b));
                break;
            default:
                System.out.println("Not Valid Operator");
                break;
        }
        
        sc.close();
    }
}

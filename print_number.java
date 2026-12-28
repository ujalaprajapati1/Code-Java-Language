import java.util.Scanner;
public class print_number {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num;

        System.out.println("How many number do youy want to print: ");
        num = sc.nextInt();

        for(int i  = 0; i <=num; i++){
            System.out.print(i+", ");
        }



        sc.close();
    }
}
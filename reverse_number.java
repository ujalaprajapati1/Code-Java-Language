import java.util.Scanner;
public class reverse_number {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num;

        System.out.print("How many number do youy want to print: ");
        num = sc.nextInt();

        for(int i  = num; i >=0; i--){
            System.out.print(i+", ");
        }



        sc.close();
    }
}
import java.util.Scanner;
public class print_even_num {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int start, end;

        System.out.print("Whast is range of number do you want to print(Even Number) Start Number: ");
        start = sc.nextInt();

        System.out.print("Whast is range of number do you want to print(Even Number) end Number: ");
        end = sc.nextInt();

        for(int i  = start; i <=end; i++){
            if(i%2 == 0){
                System.out.print(i+", ");
            }
        }



        sc.close();
    }
}
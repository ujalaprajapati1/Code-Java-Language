import java.util.Scanner;
public class large_num_find{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Largest Among Three Numbers ");
        int a,b,c;
        System.out.print("Enter 1st Numbeer: ");
        a = sc.nextInt();

        System.out.print("Enter 2nd Number : ");
        b = sc.nextInt();

        System.out.print("Enter 3rd Number: ");
        c = sc.nextInt();

        if((a>b) & (a>c)){
            System.out.println("1st Number Is Begger: "+a);
        }
        else{
            if(b>c){
                System.out.println("2nd Number Bigger : "+b);

            }
            else{
                System.out.println("3rd Number is Bigger: "+ c);
            }
        }
    }
}
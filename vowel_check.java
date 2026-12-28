//using switch case check the letter which one is vowel and wgich one not.U
import java.util.Scanner;
public class vowel_check {
    public static void main(String[] args){
        System.out.println("This Program applicable only for small letter /n");

        Scanner sc = new Scanner(System.in);

        String ch;
        System.out.print("Enter your charecter: ");
        ch = sc.next();

        switch (ch) {
            case "a":
                System.out.println("This is Vowel "+ch);
                
                break;

            case "e":
                System.out.println("This is vowel "+ ch);
                break;

            case "i":
                System.out.println("This is Vowel "+ch);
                
                break;

            case "o":
                System.out.println("This is vowel "+ ch);
                break;

            case "u":
                System.out.println("This is Vowel "+ch);
                
                break;

        
            default:
                System.out.println("This is not Vowel "+ ch);
                break;
        }

        sc.close();

    }
}

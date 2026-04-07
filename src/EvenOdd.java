import java.util.Scanner;

public class EvenOdd {
    static void main() {
        char str='P';
        String name = "rahul";
        Scanner scanner=new Scanner(System.in);
        int x=scanner.nextInt();
        if (x%2==0) {
            System.out.println("Even");
        }
        else {
            System.out.println("Odd");
        }
    }
}

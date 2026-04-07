import java.util.Scanner;

public class Array {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int ar[] =new int[n];
        for (int i = 0; i < n; i++) {
            ar[i]=scanner.nextInt();
        }

        for (int i = 0; i < n; i++) {
            System.out.print(ar[i]+" ");
        }
    }
}

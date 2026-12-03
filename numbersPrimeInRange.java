
import java.util.*;
import java.io.*;

public class numbersPrimeInRange {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter start number:");
        int st = sc.nextInt();

		System.out.println("Enter end number:");
        int end = sc.nextInt();

        for (int i = st; i <= end; i++) {
            int num = i;
            int count = 0;

            if (num <= 1) {
                System.out.println("Not prime");
                continue;
            }

            for (int j = 2; j * j <= num; j++) {
                if (num % j == 0) {
                    count++;
                    break;
                }
            }

            if (count == 0) {
                System.out.println("Prime : "+num);
            } else {
                System.out.println("Not prime : "+num);
            }
        }

        sc.close();
    }
}

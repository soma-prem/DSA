
import java.util.*;
import java.io.*;

public class isNumbersPrime {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of input:");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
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
                System.out.println("Prime");
            } else {
                System.out.println("Not prime");
            }
        }

        sc.close();
    }
}

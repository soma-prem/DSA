
import java.util.*;
import java.io.*;

public class primeFact {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number:");
        int num = sc.nextInt();

        for(int div = 2; div * div <= num; div++) {
            while(num % div == 0) {
                num = num / div;
                System.out.println(div);
            }
        }

        if(num > 1) {
            System.out.println(num);
        }
    }
}

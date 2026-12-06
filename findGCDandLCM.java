
import java.util.*;
import java.io.*;

public class findGCDandLCM {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n1:");
        int n1 = sc.nextInt();

        System.out.print("Enter n2:");
        int n2 = sc.nextInt();

        int a = n1;
        int b = n2;

        while(n2 != 0) {
            int rem = n1 % n2;
            n1 = n2;
            n2 = rem;
        }

        int gcd = n1;
        int lcm = (a * b) / gcd;

        System.out.println("GCD: " + gcd);
        System.out.println("LCM: " + lcm);
    }
}


import java.util.*;
import java.io.*;

public class reverseANumber {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number:");
		int num = sc.nextInt();
		
		while(num>0){
			System.out.println(num%10);
			num/=10;
		}
    }
}

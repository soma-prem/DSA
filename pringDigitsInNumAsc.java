
import java.util.*;
import java.io.*;

public class pringDigitsInNumAsc {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number:");
		int num = sc.nextInt();
		
		int temp = num;
		int digit = 0;
		
		while(temp>0){
			digit++;
			temp/=10;
		}
		
		while(num>0){
			int d = num/(int)Math.pow(10,digit-1);
			System.out.println(d);
			num%=(int)Math.pow(10,digit-1);
			digit--;
		}
    }
}

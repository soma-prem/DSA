
import java.util.*;
import java.io.*;

public class pattern8 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n:");
		int n = sc.nextInt();
		
		int space = n;
				
		for(int i=0;i<n;i++){
			for(int j=0;j<space;j++){
				System.out.print("  ");
			}
			space--;
			
			System.out.println("* ");
        }
    }
}

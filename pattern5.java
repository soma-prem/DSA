
import java.util.*;
import java.io.*;

public class pattern5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n:");
		int n = sc.nextInt();
		
		int stars = 1;
		int space = n/2;
		
		for(int i=0;i<=n;i++){
			for(int j=0;j<space;j++){
				System.out.print("  ");
			}
			
			for(int k=0;k<stars;k++){
				System.out.print("* ");
			}
			
			if(i<n/2){
				space--;
				stars+=2;
			}else{
				space++;
				stars-=2;
			}
			System.out.println();
        }
    }
}

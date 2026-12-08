
import java.util.*;
import java.io.*;

public class pattern6 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n:");
		int n = sc.nextInt();
		
		int istars = n/2+1;
		int ostars = n/2+1;
		int space = 1;
		
		for(int i=0;i<n;i++){
			for(int j=0;j<istars;j++){
				System.out.print("* ");
			}
			
			for(int k=0;k<space;k++){
				System.out.print("  ");
			}
			
			for(int j=0;j<ostars;j++){
				System.out.print("* ");
			}
			
			if(i<n/2){
				space+=2;
				istars--;
				ostars--;
			}else{
				space-=2;
				istars++;
				ostars++;
			}
			System.out.println();
        }
    }
}

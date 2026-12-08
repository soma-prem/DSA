
import java.util.*;
import java.io.*;

public class pattern9{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n:");
		int n = sc.nextInt();
		
		int ospace = 0;
		int ispace = n/2+1;
				
		for(int i=0;i<n;i++){
			for(int j=0;j<ospace;j++){
				System.out.print("  ");
			}
			
		    System.out.print("* ");
			for(int j=0;j<ispace;j++){
				System.out.print("  ");
			}
			
			if(i!=n/2){
				System.out.print("* ");
			}
			for(int j=0;j<ospace;j++){
				System.out.print("  ");
			}
			
			if(i<n/2){
				ospace++;
				ispace-=2;
			}else{
				ospace--;
				ispace+=2;
			}
			
			System.out.println();
        }
    }
}

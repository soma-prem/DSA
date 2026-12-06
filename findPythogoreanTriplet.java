
import java.util.*;
import java.io.*;

public class findPythogoreanTriplet {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base - height - hypothenieos:");
        int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		int n3 = sc.nextInt();
		
		if(Math.pow(n1,2)+Math.pow(n2,2)==Math.pow(n3,2)){
			System.out.println("true");
		}else if(Math.pow(n2,2)+Math.pow(n3,2)==Math.pow(n1,2)){
			System.out.println("true");
		}else if(Math.pow(n3,2)+Math.pow(n1,2)==Math.pow(n2,2)){
			System.out.println("true");
		}else{
			System.out.println("false");
		}

        
    }
}

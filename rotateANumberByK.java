
import java.util.*;
import java.io.*;

public class rotateANumberByK {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number:");
		int num = sc.nextInt();
		
		System.out.println("Enter value of k:");
		int k = sc.nextInt();
		
		int count = 0;
		int temp = num;
		while(temp>0){
			count++;
			temp/=10;
		}
		k = k%count;
		if(k<0){
			k = k+count;
		}
		int div = 1;
		int mul = 1;
		for(int i=0;i<count;i++){
			if(i<k){
				div = div*10;
			}else{
				mul = mul*10;
			}
		}
		
		int q = num/div;
		int r = num%div;
		System.out.println(r*mul+q);
    }
}

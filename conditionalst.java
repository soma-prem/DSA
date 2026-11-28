import java.util.*;
import java.io.*;

public class conditionalst{
	public static void main(String args[]){
		int a = 11;
		if(a>10){
			System.out.println("a is greater than 10");
		}else if(a<10){
			System.out.println("a is less than 10");
		}else{
			System.out.println("a is 10");
		}
		
		switch(Integer.compare(a,10)){
			case 1:
				System.out.println("a is greater than 10");
				break;
			case -1:
				System.out.println("a is less than 10");
				break;
			case 0:
				System.out.println("a is 10");
				break;
			default:
				System.out.println("wrong a");
		}
	}
}
		
package org.sp.tendemloop;
import java.util.Scanner;
public class Problem3 {
	
	

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the Number");
	        int n = sc.nextInt(); 
	        int limit = (n % 2 == 0) ? n - 1 : n;
	        int count = (limit + 1) / 2;
	        for (int i = 0; i < count; i++) {
	            System.out.print(2 * i + 1 + (i < count - 1 ? ", " : ""));
	        }
	        sc.close();
	    }
	}



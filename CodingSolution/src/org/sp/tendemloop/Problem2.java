package org.sp.tendemloop;
import java.util.Scanner;
public class Problem2 {

	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the Number how many odd u want??");
	        int n = sc.nextInt(); 
	        for (int i = 0; i < n; i++) {
	            System.out.print(2 * i + 1 + (i < n - 1 ? ", " : ""));
	        }
	        sc.close();
	    }
	}



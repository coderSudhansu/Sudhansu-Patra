package org.sp.tendemloop;
import java.util.Scanner;
public class Problem1 {



	static class Calculator{
	   
	        public double calculate(double a, double b, String op) {
	            switch (op.toLowerCase()) {
	                case "add": return a + b;
	                case "subtract": return a - b;
	                case "multiply": return a * b;
	                case "divide": return b != 0 ? a / b : Double.NaN;
	                default: throw new IllegalArgumentException("Invalid operation");
	            }
	        }
	
	}
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a: ");
	        double a = sc.nextDouble();
	        System.out.print("Enter b: ");
	        double b = sc.nextDouble();
	        System.out.print("Enter operation (add, subtract, multiply, divide): ");
	        String op = sc.next();
	        System.out.println("Result: " + new Calculator().calculate(a, b, op));
	        sc.close();
	    }
	}



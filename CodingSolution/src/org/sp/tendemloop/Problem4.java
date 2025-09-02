package org.sp.tendemloop;
import java.util.*;
public class Problem4 {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	      
	        String line = sc.nextLine().trim();
	        String[] parts = line.split("[,\\s]+");
	        List<Integer> nums = new ArrayList<>();
	        for (String p : parts) if (!p.isEmpty()) nums.add(Integer.parseInt(p));
	        Map<Integer, Integer> res = new LinkedHashMap<>();
	        for (int i = 1; i <= 9; i++) res.put(i, 0);
	        for (int num : nums) {
	            for (int i = 1; i <= 9; i++) {
	                if (num % i == 0) res.put(i, res.get(i) + 1);
	            }
	        }
	        System.out.println(res); 
	        sc.close();
	    }
	}



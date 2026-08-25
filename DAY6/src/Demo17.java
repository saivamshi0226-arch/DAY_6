import java.util.*;
public class Demo17 {
	    public static void main(String[] args) {
	        int[] a = {10, 40, 30};
	        int[] b = {30, 40, 50};
	        Set<Integer> intersection = new HashSet<>();
	        for (int x : a) {
	            for (int y : b) {
	                if (x == y) {
	                    intersection.add(x);
	                }
	            }
	        }
	        System.out.println("Intersection: " + intersection);
	    }
	}
import java.util.HashSet;
public class Demo18 {
	    public static void main(String[] args) {
	        String[] a = {"grapes","orange","apple"};
	        String[] b = {"apple","bannana","orange"};
	        HashSet<String> intersection = new HashSet<>();
	        for (String x : a) {
	            for (String y : b) {
	                if (x == y) {
	                    intersection.add(x);
	                }
	            }
	        }
	        System.out.println("Intersection: " + intersection);
	    }
	}


public class Demo15 {
	public static void main(String[] args) {
	    String[] names = {"Rahul", "Akash", "Ravi"};
	    int[] numbers = {10, 20, 30};
	    String[] union = new String[names.length];
	    for (int i = 0; i < names.length; i++) {
	        union[i] = names [i ] + numbers [ i];
	    }
	    System.out.println("Union:");
	    for (int i = 0; i < union.length; i++) {
	        System.out.println(union[i]);
	    }
	}
}

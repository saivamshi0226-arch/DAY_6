
public class Demo13 {
	public static void main(String[] args) {
	    String[] array1 = {"Apple", "Banana", "Mango"};
	    String[] array2 = {"Orange", "Grapes", "Pineapple"};
	    String[] merged = new String[array1.length + array2.length];
	    for (int i = 0; i < array1.length; i++) {
	        merged[i] = array1[i];
	    }
	    for (int i = 0; i < array2.length; i++) {
	        merged[array1.length + i] = array2[i];
	    }
	    System.out.println("Merged Array:");
	    for (int i = 0; i < merged.length; i++) {
	        System.out.println(merged[i]);
	    }
	}
}
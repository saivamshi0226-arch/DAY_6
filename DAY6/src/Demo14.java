
public class Demo14 {
	public static void main(String[] args) {
		    String[] array1 = {"Apple", "Banana", "Mango"};
		    String[] array2 = {"Mango", "Orange", "Apple"};
		    String[] union = new String[array1.length + array2.length];
		    int k = 0;
		    for (int i = 0; i < array1.length; i++) {
		        boolean found = false;
		        for (int j = 0; j < k; j++) {
		            if (union[j].equals(array1[i])) {
		                found = true;
		                break;
		            }
		        }
		        if (!found) {
		            union[k] = array1[i];
		            k++;
		        }
		    }
		    for (int i = 0; i < array2.length; i++) {
		        boolean found = false;
		        for (int j = 0; j < k; j++) {
		            if (union[j].equals(array2[i])) {
		                found = true;
		                break;
		            }
		        }
		        if (!found) {
		            union[k] = array2[i];
		            k++;
		        }
		    }
		    System.out.println("Union of arrays:");
		    for (int i = 0; i < k; i++) {
		        System.out.println(union[i]);
		    }
		}
	}


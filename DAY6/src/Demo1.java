
public class Demo1 {
public static void main(String[] args) {
	int[] marks= {10,20,30,40,50,60};
	int target=80;
	int left=0;
	int right=marks.length-1;
	while(left<right) {
		int sum=marks[left]+marks[right];
		if(sum==target) {
			System.out.println("Marks Found:" + marks[left] + " and " +marks[right]);
			break;
		}
		else if(sum<target) {
			left++;
		}
		else {
			right--;
			 }
		}
	}
}

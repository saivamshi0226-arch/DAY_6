
public class Demo10 {
public static void main(String[] args) {
	int[] marks= {100,60,50,70,80};
	int[] prefixsum=new int[marks.length];
	prefixsum[0]=marks[0];
	for (int i=1;i<marks.length;i++) {
		prefixsum[i]=prefixsum[i-1]+marks[i];
	}
	int sum=prefixsum[4];
	System.out.println("Total Marks = " +sum);
}
}

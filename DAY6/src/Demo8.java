
public class Demo8 {

public static void main(String[] args) {
	int[] marks= {80,90,-40,40,-50,30,60};
	int currentmarks=0;
	int bestmarks=0;
	for (int i=0;i<marks.length;i++) {
		currentmarks=currentmarks+marks[i];
		if(currentmarks<0) {
			currentmarks=0;
		}
		if(currentmarks>bestmarks) {
			bestmarks=currentmarks;
		}
	}
	System.out.println("Maximum Marks=" + bestmarks);
}
}

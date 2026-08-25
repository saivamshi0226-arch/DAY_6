
public class Demo11 {
    public static void main(String[] args) {
        int[] marks = {60, 95, 80, 75, 85};
        int[] prefixSum = new int[marks.length];
        prefixSum[0] = marks[0];
        for (int i = 1; i < marks.length; i++) {
            prefixSum[i] = prefixSum[i - 1] + marks[i];
        }
        int sum1 = prefixSum[1];
        int sum2 = prefixSum[2] - prefixSum[1];
        int sum3 = prefixSum[3] - prefixSum[2];
        System.out.println("Subarray 1 Sum = " + sum1);
        System.out.println("Subarray 2 Sum = " + sum2);
        System.out.println("Subarray 3 Sum = " + sum3);
    }
}

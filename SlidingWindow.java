
public class SlidingWindow{
    //Maximum Sum Subarray of Size K (fixed window)
    public static int maxSubArray(int[] arr, int k) {

        int windowSum = 0;

        //window size (fixed as k)
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        int maxlength = windowSum;

        for (int i = k; i < arr.length; i++) {
            windowSum = windowSum + arr[i] - arr[i - k];
            maxlength = Math.max(maxlength, windowSum);
        }
        return maxlength;
    }
    public static void main(String[] args) {
        int [] arr = { 3, 4, 5, 6, 7, 8, 9 };
        int k = 3;
        System.out.println(maxSubArray(arr, k));
    }
}
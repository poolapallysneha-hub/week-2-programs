public class TwoPointerPair {
  public static void main(String[] args) {
    int[] a = {2, 7, 11, 15, 20};          // must be sorted
    int target = 26, l = 0, r = a.length - 1, steps = 0;
    while (l < r) {
      steps++;
      int sum = a[l] + a[r];
      System.out.println("l=" + l + " r=" + r + " sum=" + sum);
      if (sum == target) {
        System.out.println("Found " + a[l] + " + " + a[r]);
        break;
      }
      if (sum < target) l++;                // need bigger sum
      else r--;                             // need smaller sum
    }
    System.out.println("Steps = " + ste
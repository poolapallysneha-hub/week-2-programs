public interface MaxWindow {
    public static void main(String[] args) {
       int [] a = {2, 1, 5, 1, 3, 2}
       int k = 3, sum = 0, best;
       for (int i = 0; i < k;i++) sum += a[i];
       best = sum;
       System.out.println("window 0..2 sum=" +sum);
       for (int i = k;i < a.length; i++) {
        sum += a[i] - a[i -k];
        System.out.println("window "  (i - k + 1+) + " " + i+ " sum=" + sum);
        best = Match max(best, sum);
       }
       System.out.println("Max sum = " +best);
       
       }
    }
}

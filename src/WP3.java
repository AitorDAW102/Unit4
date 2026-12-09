import java.util.Scanner;

public class WP3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] array=fizzArray(n);
        for (int i=0;i<array.length;i++){
            System.out.print(array[i]);
            if (i!=array.length-1){
                System.out.print(", ");
            }
        }
    }

    private static int[] fizzArray(int numero) {
        int[] nums= new int[numero];
        for (int i=0;i<nums.length;i++){
            nums[i]=i;
        }
        return nums;
    }
}

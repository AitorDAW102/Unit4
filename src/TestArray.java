import java.util.Scanner;

public class TestArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] nums = new int[5];

        for (int pos=0; pos<nums.length;pos++){
            System.out.print("Valor para array: ");
            nums[pos]=sc.nextInt();
        }
        for (int pos=0; pos<nums.length;pos++){
            System.out.print(nums[pos]);
            if (pos!=nums.length-1){
                System.out.print(", ");
            }
        }
        for (int numero: nums){
            System.out.println(numero);
        }

    }
}

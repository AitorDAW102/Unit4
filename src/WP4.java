import java.util.Arrays;

public class WP4 {
    public static void main(String[] args) {
        int[] nums1 = {6, 2, 5, 3};
        int[] nums2 = {1,2};
        int[] nums3 = {1};


        int[] array1=shiftLeft(nums1);
        int[] array2=shiftLeft(nums2);
        int[] array3=shiftLeft(nums3);

        System.out.println(Arrays.toString(array1));
        System.out.println(Arrays.toString(array2));
        System.out.println(Arrays.toString(array3));
    }

    public static int[] shiftLeft(int[] array) {
        int[] arrayModi = new int[array.length];
        for (int i=0; i<array.length;i++){
            if (i==0){
                arrayModi[arrayModi.length-1]=array[i];
            } else {
                arrayModi[i-1]=array[i];
            }
        }
        return arrayModi;
    }


}

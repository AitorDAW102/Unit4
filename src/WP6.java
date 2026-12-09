public class WP6 {
    public static void main(String[] args) {
        int[] nums1 = {1,2,4,5,8,7};
        System.out.println(espacio(nums1));
    }

    public static int espacio(int[] array) {
        int space=0;
        for (int i = 1; i < array.length; i++) {
            int temp = Math.abs(array[i] - array[i - 1]);
            if (i==1){
                space=temp;
            }
            if (temp < space) {
                space = temp;
            }
        }
        return space;
    }
}

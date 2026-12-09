public class WP2 {
    public static void main(String[] args) {
        int[] nums1={1, 2, 3};
        int[] nums2={1, 5, 3, 7, 1};
        int[] nums3={5};
        System.out.println(maxTripe(nums1));
        System.out.println(maxTripe(nums2));
        System.out.println(maxTripe(nums3));
    }

    private static int maxTripe(int[] nums) {
        int primero = nums[0];
        int medio = nums[nums.length/2];
        int ultimo = nums[nums.length-1];

        if(primero>medio&&primero>ultimo) {
            return primero;
        } else if (medio>primero&&medio>ultimo){
            return medio;
        } else{
            return ultimo;
        }
    }

}

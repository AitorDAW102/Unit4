public class ArrayClone {
    public static void main(String[] args) {
        int[] nums ={2,3,4,5};
        int[] numsCopia = nums.clone();
        numsCopia[2]=0;

        for (int pos=0; pos<nums.length;pos++){
            System.out.print(nums[pos]);
            if (pos!=nums.length-1){
                System.out.print(", ");
            }
        }
        System.out.println();
        for (int pos=0; pos<numsCopia.length;pos++){
            System.out.print(numsCopia[pos]);
            if (pos!=numsCopia.length-1){
                System.out.print(", ");
            }
        }


    }
}

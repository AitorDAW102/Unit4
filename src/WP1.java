public class WP1 {
    public static void main(String[] args) {
        int[] nums1 = {1,3,4,5};
        int[] nums2 = {2,1,3,4,5};
        int[] nums3 = {1,1,1,1};
        System.out.println("¿Hay mala suerte aqui:? "+unlucky(nums1));
        System.out.println("¿Hay mala suerte aqui:? "+unlucky(nums2));
        System.out.println("¿Hay mala suerte aqui:? "+unlucky(nums3));
    }

    public static boolean unlucky(int[] array){
        boolean cumple=false;
        for (int pos=1; pos<array.length;pos++){
            if(array[pos]==3&&array[pos-1]==1){
                cumple=true;
            }

        }
        return cumple;
    }
}

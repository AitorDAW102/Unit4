public class WP7 {
    public static void main(String[] args) {
        int[] array1={1,2,3,4,5,6};
        int[] array2={1,1,1,2,1};

        System.out.println(areDifferent(array1));
        System.out.println(areDifferent(array2));
    }

    private static boolean areDifferent(int[] array) {
        boolean diferentes=true;
        for (int i=0;i< array.length;i++){
            for(int j = i+1;j< array.length;j++){
                if (array[i]==array[j]){
                    diferentes=false;
                    break;
                }
            }
        }
        return diferentes;
    }
}

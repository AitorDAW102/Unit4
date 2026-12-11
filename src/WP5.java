public class WP5 {
    public static void main(String[] args) {
        int[] array1={1,2,2,3,4,4};
        int[] array2={1,1,2,1,1};
        int[] array3={1,1,1,1,1};

        System.out.println(contarGrupos(array1));
        System.out.println(contarGrupos(array2));
        System.out.println(contarGrupos(array3));
    }

    private static int contarGrupos(int[] array) {
        boolean grupo =false;
        int num=0;

        for (int i=1;i<array.length;i++){
            if (array[i] == array[i - 1]) {
                if (!grupo) {
                    num++;
                    grupo = true;
                }
            } else {
                grupo = false;
            }
        }
        return num;
    }
}

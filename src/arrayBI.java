import java.util.Arrays;

public class arrayBI {
    public static void main(String[] args) {
        int [][] matriz={{1,4,5},{6,2,5}};
        System.out.println(matriz.length);
        System.out.println(matriz[0].length);

        for (int i=0;i<matriz.length;i++){
            for(int j=0;j<matriz[i].length;j++){
                System.out.print(matriz[i][j]);
                if (j!=matriz[i].length-1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }

        for (int[] array: matriz){
            for (int num:array){
                System.out.println(num);
            }
        }
    }
}

public class A4EJ4 {
    public static void main(String[] args) {
        int[][] array = new int[5][8];
        for (int i=0;i<array.length;i++){
            for(int j=0;j<array[i].length;j++){
                System.out.print(array[i][j]);
                if (j!=array[i].length-1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }
}

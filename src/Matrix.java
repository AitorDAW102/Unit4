import java.util.Random;

public class Matrix {
    private int[][] array;
    public Matrix(int nFilas, int nColumn){
        array = new int[nFilas][nColumn];
    }
    public void generateMatrix(int nMax){
        Random random = new Random();
        for (int i=0;i<array.length;i++){
            for (int j=0;j<array[i].length;j++){
                array[i][j]=(random.nextInt(nMax));
            }
        }
    }
    public void printMatrix(){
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
    public int sumTotal(){
        int sum=0;
        for (int i=0;i<array.length;i++){
            for (int j=0;j<array[i].length;j++){
                sum=sum+array[i][j];
            }
        }
        return sum;
    }
    public int[] sumTodasFilas(){
        int[] sum= new int[array.length];
        for (int i=0;i<array.length;i++){
            for (int j=0;j<array[i].length;j++){
                sum[i]=sum[i]+array[i][j];
            }
        }
        return sum;
    }
    public int sumFila(int nFila){
        if (nFila<=array.length){
            int sum=0;
            for (int i=0;i<array[nFila].length;i++){
                sum=sum+array[nFila][i];
            }
            return sum;
        } else {
            return 0;
        }
    }
    public double mediaFila(int nFila){
        if (nFila<=array.length){
            return (double) sumFila(nFila) /(array.length);
        } else {
            return 0;
        }
    }
    public int[] sumTodasColumn() {
        int[] sum = new int[array[0].length];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                sum[j] = sum[j] + array[i][j];
            }
        }
        return sum;
    }
    public int sumColumn(int nColumn){
        if (nColumn<=array[0].length){
            int sum=0;
            for (int i=0;i<array.length;i++){
                sum=sum+array[i][nColumn];
            }
            return sum;
        } else {
            return 0;
        }
    }
    public double mediaColumn(int nColumn){
        if (nColumn<=array[0].length){
            return (double) sumFila(nColumn) /(array[nColumn].length);
        } else {
            return 0;
        }
    }

    public double mediaTotal(){
        return (double) sumTotal() /(array.length*array[0].length);
    }
}

public class TestMatrix {
    public static void main(String[] args) {
        Matrix matrix = new Matrix(6,7);
        matrix.generateMatrix(100);
        System.out.println(matrix.mediaColumn(1));
        System.out.println(matrix.mediaFila(1));
        System.out.println(matrix.sumColumn(1));
        System.out.println(matrix.sumFila(1));
        for (int i=0;i<matrix.sumTodasColumn().length;i++){
            System.out.print(matrix.sumTodasColumn()[i]);
            if (i!= matrix.sumTodasColumn().length-1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        for (int i=0;i<matrix.sumTodasFilas().length;i++){
            System.out.print(matrix.sumTodasFilas()[i]);
            if (i!= matrix.sumTodasFilas().length-1) {
                System.out.print(", ");
            }
        }
        System.out.println();
        System.out.println(matrix.sumTotal());
        matrix.printMatrix();
        System.out.println(matrix.mediaTotal());
    }
}

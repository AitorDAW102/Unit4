import java.util.Random;

public class A4EJ5 {
    public static void main(String[] args) {
        int[][] temperatura = new int[5][5];
        assignTemperatures(temperatura);
        System.out.println(calculateAverage(temperatura));
        printTemperatures(temperatura);
    }

    private static void printTemperatures(int[][] temperatura) {
        for (int i=0;i<temperatura.length;i++){
            for(int j=0;j<temperatura[i].length;j++){
                System.out.print(temperatura[i][j]);
                if (j!=temperatura[i].length-1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }

    private static double calculateAverage(int[][] temperatura) {
        int sum =0;
        int cantidad=0;
        double media;
        for (int i=0;i<temperatura.length;i++){
            for (int j=0;j<temperatura[i].length;j++){
                sum=sum+temperatura[i][j];
                cantidad++;
            }
        }
        media = (double) sum /cantidad;
        return media;
    }

    private static void assignTemperatures(int[][] temperatura) {
        Random random = new Random();
        for (int i=0;i<temperatura.length;i++){
            for (int j=0;j<temperatura[i].length;j++){
                temperatura[i][j]=(random.nextInt(51));
            }
        }
    }
}

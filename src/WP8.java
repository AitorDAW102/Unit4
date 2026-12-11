public class WP8 {
    public static void main(String[] args) {
        char[] array1={'a','b','c','d'};
        char[] array2={'a','b','d','a','c','b','b'};
        char[] array3={'a','a','b','b','c','c','d','d'};

        System.out.println(contarGruposChar(array1));
        System.out.println(contarGruposChar(array2));
        System.out.println(contarGruposChar(array3));
    }

    private static int contarGruposChar(char[] array) {
        int numA = 0;
        int numB = 0;
        int numC = 0;
        int numD = 0;

        for (char c : array) {
            if (c == 'a') {
                numA++;
            } else if (c == 'b') {
                numB++;
            } else if (c == 'c') {
                numC++;
            } else if (c == 'd') {
                numD++;
            }
        }

        int minAB = Math.min(numA, numB);
        int minCD = Math.min(numC, numD);
        return Math.min(minAB, minCD);
    }
}

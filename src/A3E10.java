import java.util.Scanner;

public class A3E10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int dato=sc.nextInt();
        if (esCapicua(dato)){
            System.out.println("Es capicua");
        }else {
            System.out.println("No es capicua");
        }
    }
    static boolean esCapicua(int dato){
        String txt=String.valueOf(dato);
        char[] original=txt.toCharArray();
        char[] invertido = new char[original.length];
        for (int i=0;i<original.length;i++){
            invertido[i]=original[original.length-i-1];
        }
        for (int i=0;i<original.length;i++){
            if (original[i]!=invertido[i]){
                return false;
            }
        }
        return true;
    }
}

import java.util.Arrays;
import java.util.Random;

public class busqueda {
    public static void main(String[] args) {
        Random r = new Random();
        int [] array = new int[100];

        for (int i=0;i<array.length;i++){
            array[i]=i*14;
        }
        int key=array[r.nextInt(array.length)];
        System.out.println(key);
        int pos = busquedaBinaria(array,key);

        System.out.println("El numero "+key+" esta en la posicion "+pos);
    }

    static int busquedaBinaria(int[] array, int key){
        int posIzquierda=0;
        int posDerecha=array.length-1;
        int centro = 0;
        while (posDerecha>=posIzquierda){
            centro = (posIzquierda+posDerecha)/2;
            if (array[centro]<key){
                posIzquierda=centro+1;
            } else if(array[centro]>key){
                posDerecha=centro-1;
            }else{
                return centro;
            }
        }
        return -1;
    }
}

import java.util.Scanner;

public class TestDog {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Dog dog1 = new Dog("Rony");

        dog1.bark();

        Dog[] myDogs = new Dog[3];

        for (int pos=0; pos<myDogs.length;pos++){
            System.out.print("Nombre del perro: ");
            myDogs[pos]=new Dog(sc.nextLine());
        }

        for (Dog perro: myDogs){
            System.out.println(perro.name);
            perro.bark();
        }
    }
}

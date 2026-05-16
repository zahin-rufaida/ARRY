import java.util.Scanner;

public class ArraySearch {

    public static void main(String[] args) {

        int arr[] = new int[10];

        Scanner sc = new Scanner(System.in);

        System.out.println("Provide the 10 values: ");

        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Key: ");

        int key = sc.nextInt();

        sc.close();

        for (int i = 0; i < 10; i++) {

            if (arr[i] == key) {

                System.out.println("Found the key at index: " + i);

                break;
            }
        }
    }
}
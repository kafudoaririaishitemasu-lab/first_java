import java.util.Scanner;
public class ArrayDemo {
    public static void main(String[] args) {

        Scanner numb = new Scanner(System.in);
        System.out.println("Enter a array size");
        int a = numb.nextInt();
        int array[] = new int[a];
        System.out.println("Enter array elements");
        for(int i = 0; i < a; i++)
        {
            array[i] = numb.nextInt();
        }
        for(int i = 0; i < a; i++)
        {
            System.out.println("a["+i+"] = "+array[i]);
        }

    }
}

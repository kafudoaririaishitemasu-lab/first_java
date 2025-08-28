import java.util.Scanner;

public class SmallestMissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < size; i++){
            System.out.print("Enter element "+(i+1)+" : ");
            arr[i] = sc.nextInt();
        }
        int sp = 0;
        int ep = size-1;
        int mid = (sp+ep) / 2;
        while (sp<= ep){
            if(mid == 0 && (arr[mid] - mid == 2)){
                System.out.println(arr[mid]-1+" is Missing number");
                break;
            }else if((arr[mid] - arr[mid+1]) == 2){
                System.out.println(arr[mid]-1+" is Missing number");
                break;
            }else if((arr[mid]-1) == mid){
                sp = mid+1;
            }else {
                ep = mid-1;
            }
            mid = (sp+ep) / 2;
        }
    }
}

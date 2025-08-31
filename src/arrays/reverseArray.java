package arrays;
import java.util.Scanner;

public class reverseArray {
    public static void print(int[] arr){
        System.out.print("[");
        for (int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " , " );
        }
        System.out.print("]");
        System.out.println();
    }
    public static void swap(int[] arr, int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {2,4,6,8,10,12,14,16,18};
        int n = arr.length;
        print(arr);
        int i=0,j=n-1;
        while (i<j){
            swap(arr,i,j);
            i++;
            j--;
        }
        print(arr);
    }
}


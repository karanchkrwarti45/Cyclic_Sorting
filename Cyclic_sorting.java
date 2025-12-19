
import java.util.Scanner;

public class Cyclic_sorting{
    public static void main(String[] args) {               //when numbers from 0 to n-1
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter size of an array : ");
        int n = sc.nextInt();
        System.out.print("Enter elements of an array : ");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Sorted Array is : ");
        cyclic(arr);
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }

    private static void cyclic(int[] arr){
        int n = arr.length;
        int i=0;
        while(i<n){
            if(arr[i] == i) i++;
            else{
                int idx = arr[i];
                int temp = arr[idx];
                arr[idx] = arr[i];
                arr[i] = temp;
            }
        }
    }
}
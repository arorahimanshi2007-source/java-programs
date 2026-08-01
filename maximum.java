import java.util.Scanner;

public class maximum {
    public static void main(){
         int arr[] = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int max = arr[0];
        int min = arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        for(int i =0;i<arr.length;i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
            System.out.println("maximum element in the array is " + max);
            System.out.println("minimum element in the array is: " + min);
        
    }
}

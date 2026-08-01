import java.util.Scanner;
public class sumofarray {
    public static void main(String[] args){
        int arr[] = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int sum =0;
        for(int i=0;i<arr.length;i++){
            sum = sum +arr[i];
        }
        System.out.print(sum);
    }
}

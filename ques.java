import java.util.Scanner;
// public class ques {
//     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
    //     int balance = sc.nextInt();
    //    int amount = sc.nextInt();

    //    double bill;
    //    if(units<=100){
    //     bill = units *5;
    //    }
    //    else if(units<=200){
    //     bill = (100*5) + ((units -100)*7);
    //    }
    //    else{
    //     bill = (100*5) + (200*7) + ((units-200)*10);
    //    }
    //     System.out.println("Electricity Bill = ₹" + bill);



        //  if(balance>amount){
        //     if(amount % 100 == 0){
        //         System.out.println("Transacton Sucessful");
        //     }
        //     else {
        //         System.out.println("invalid amount");
        //     }
        //  }

        // int days = sc.nextInt();

        // double amt;
        // if(days<=5){
        //     amt = days * 2;
        // }
        // else if(days<=10){
        //     amt = (5*2) + ((days - 5)*5);
        // }
        // else{
        //     amt = (5*2) + (5*10) + ((days-10)*10);

        // }

        // System.out.println(amt);
     

    //   System.out.println("enter size of array");
    //   int n = sc.nextInt();
    //   int[] arr = new int[n];   
      
    //   for(int i = 0;i<n;i++){
    //     arr[i]= sc.nextInt();
    //   }
    //   int present = 0;
    //   for(int i=0;i<n;i++){
    //     if(arr[i] == 1){
    //         present++;
    //     }
    // }
    //    System.out.println(present);




    class BankAccount{
        String name;
        int acc_number;
        int balance;
    
      
    BankAccount(String a,int b,int c){
         name = a;
        acc_number =b;
       
        balance=c;
    }

     void display() {
        System.out.println("Customer Name  : " + name);
        System.out.println("Account Number : " + acc_number);
        System.out.println("Balance        : " + balance);
    }

}


public class ques{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int accNo = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        int bal = sc.nextInt();
        BankAccount b = new BankAccount(name, accNo, bal);
        b.display();
    }
}




       
        




    
    // }
// }

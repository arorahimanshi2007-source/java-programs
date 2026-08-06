// import java.util.Scanner;

// class exam {
//     int id;
//     String name;
//     static int totalStudents = 0;

//     exam(int a, String b) {
//         id = a;
//         name = b;
//         totalStudents++;
//     }

//     void display() {
//         System.out.println("Student ID : " + id);
//         System.out.println("Student Name : " + name);
//         System.out.println();
//     }
// }

// public class exam{
//     public static void main(String[] args) {
        
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();
//         sc.nextLine();

//         Student[] s = new Student[n];

//         for (int i = 0; i < n; i++) {
//             int id = sc.nextInt();
//             sc.nextLine();
//             String name = sc.nextLine();

//             s[i] = new Student(id, name);
//         }

//         for (int i = 0; i < n; i++) {
//             s[i].display();
//         }

//         System.out.println("Total Students = " + Student.totalStudents);

//         sc.close();
//     }
// }






// class employee{
//     void calculate_bonus(double salary){
//         double bonus = salary*0.10;
//         System.out.println("bonus = "+ bonus );
//     }
//     void calculate_bonus(double salary,int experience){
//         double bonus = salary * 0.20;

//         System.out.println("bonus = " + bonus);
//     }
//     void calculate_bonus(double salary,int experience,char rating){
//         double bonus = salary * 0.20;

//          System.out.println("bonus = " + bonus);

     
//     }
// }

// public class exam{
//     public static void main(String[] args) {
//         employee e = new employee();
//         e.calculate_bonus(50000);
//         e.calculate_bonus(50000,5);
//         e.calculate_bonus(50000,5,'A');
//     }
// }




class product{
    int product_ID;
    String product_name;
    int price;

    product(int product_ID,String product_name,int price){
        this.product_ID = product_ID;
        this.product_name = product_name;
        this.price = price;
    }

    
}

class electronics extends product{
    String warrenty;
    electronics(int product_ID,String product_name,int price,String warrenty){
                    super(product_ID,product_name,price);
                    this.warrenty = warrenty;
    }

    void display(){
        System.out.println("product_ID = " + product_ID);
        System.out.println("product_name = " + product_name);
        System.out.println("price = " + price);
        System.out.println("warrenty = " + warrenty);
    }

    
}

public class exam{
    public static void main(String[] args) {
        electronics e = new electronics(100,"laptop",50000,"2 years");
        e.display();

    }
}

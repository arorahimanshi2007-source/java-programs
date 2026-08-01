// class Student{
//     String name;
//    private int age;


//     //setter
//     void setAge(int age){
//         this.age = age;
//     }

//     //getter
//     int getAge(){
//         return age;
//     }
// }



// public class encapsulation{
//     public static void main(String[] args){
//         Student s = new Student();
//         s.name = "himzi";
//         s.setAge(20);
//         System.out.println(s.getAge());
//         System.out.println(s.name);
        

//     }
// }   








// class bankAccount{
//     private int balance;

//     void deposite(double amount){
//         balance += amount;
//     }
//     void withdraw(double amount){
//         if(balance>=amount){
//             balance-=amount;
//         }
//     }

//     double getBalance(){
//         return balance;

//     }
// }


// class encapsulation{
//     public static void main(String[] args){
//         bankAccount b = new bankAccount();
//         b.deposite(10000);
//         b.withdraw(3000);
//        System.out.println(b.getBalance()); 
//     }
// }





// class User{
//     private String email;
//     private String password;

//     void setPass(String password){
//         if(password.length()>8){
//             this.password = password;
//         }
//     }

//     String getPass(){
//         return password;
//     }

//     void setEmail(String email){
//         this.email = email;
//     }
//     String getEmail(){
//         return email;
//     }

// }

// class encapsulation{
//     public static void main(String[] args){
//         User u = new User();
//         u.setPass("himanshii");
//         System.out.println(u.getPass());

//         u.setEmail("himanshiarora18");
//         System.out.println(u.getEmail());
//     }
// }




class User{
    private String email;
    private String password;

    void setPass(String password){
        if(password.length()>8){
            this.password = password;
        }
    }
}

class encapsulation{
    public static void main(String[] args) {
        User u = new User();
        System.out.println(u.password);
    }
}

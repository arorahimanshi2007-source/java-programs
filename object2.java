// class Student{
//     String name;
//     int rollno;
//     String course;
    

//     Student(){
//         System.out.println("Default constructor is called");
//     }

//     Student(String name, int rollno , String course){
//         this.name = name;
//         this.rollno = rollno;
//         this.course = course;
//         System.out.println("Parameterized constructor");
//     }

//     void display(){
//         System.out.println("Name : " + name);
//         System.out.println("rollno : " + rollno);
//         System.out.println("course: " + course);
//     }

//     void study(){
//         System.out.println(name+ " is studying java");
//     }
    


// }




// public class object2 {
//     public static void main(String[] args) {

//         Student himanshi = new Student();
//         Student vasu = new Student("vasu",1350,"AI"); 
    
//     vasu.display();
//     himanshi.study();
//     vasu.study();

// }
// }



class Student{
    String name;
    int rollno;
    String course;
    static String college = " chitkara university";
    
}






public class object2{
    // static{
    //     System.out.println("static block");
    // }

    // static{
    //     System.out.println("static123 block");
    // }





    public static void main(String[] args){
        // System.out.println("Main block");
        Student himzi = new Student();
        himzi.name = "Mukesh";
        himzi.rollno = 2345;
        himzi.course = "AI";
        // himzi.college = "IIT BOMBAY";

        System.out.println(himzi.college);


        Student himanshi = new Student();
        himanshi.name = "himanshi";
        himanshi.rollno=8970;
        himanshi.course = "AI";

        System.out.println(himanshi.college);

    }
}
class student{
        String name;
        static String college = "chitkara university";

        student(String name){
            this.name = name;
        }
        void display(){
            System.out.println("college is " + college);
        }

    }
    public class Staticc {
    public static void main(String[] args){
          
        student s1= new student("himzi");
        student s2 = new student("himanshi");
        s1.display();
        s2.display();

        student.college = "CGC landran";
        s1.display();
        s2.display();
 
    }
}

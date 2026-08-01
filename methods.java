public class methods {

    // public static void greet(){
    //     System.out.println("Good Morning");
    // }
    // public static void main(String[] args){
    //    greet();    
    //   
    // //    greet is a method which is calling in main.
    // }

    public static void one(){
        System.out.println("enter in one");
        two();
    }

    public static void two(){
        System.out.println("now enter in two");
        three();
    }

    public static void three(){
        System.out.println("enter in three");
    }


    public static void main(String[] args){
        System.out.println("Starting methods:");
        one();
        System.out.println("end");
    }


    
}

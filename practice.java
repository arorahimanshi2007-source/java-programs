class shape{
    void area(){
        System.out.println("area");
    }
    
}
class circle extends shape{
    @Override
    void area(){
        System.out.println("area of circle is: "+ "pi * r * r");
    }
}
class rectangle extends shape{
    @Override
    void area(){
        System.out.println("area of rectangle");
    }
}

public class practice {
    public static void main(String[] args) {
        shape s1;
        s1 = new circle();
        s1.area();
       
    }
}



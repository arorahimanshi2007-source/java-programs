// class Animal{
//     void eat(){
//         System.out.println("animal is eating");
//     }
// }
// class Dog extends Animal{
//     void bark(){
//         System.out.println("bhau bhau");
//     }
// }                    // puppy inherit dog class shows multilevel inheritance.
// class Puppy extends Dog{
//     void play(){
//         System.out.println("puppy is puppying");
//     }
// }

// class cat extends Animal{
//     void meaw(){
//         System.out.println("meaww meaww");
//     }

    
// }


// public class inheritance{
//     public static void main(String[] inheritance){
//         Dog d = new Dog();
//         // d.bark();
//         // d.eat();
//         // Puppy p = new Puppy();
//         // p.eat();
//         // p.bark();
//         // p.play();


//         cat c = new cat();
//         c.meaw();
//         d.bark();



//     }
// }









// super keyword:-

class Animal{
    void eat(){
        System.out.println("ANIMAL IS EATING FOOD");
    }
}

class monkey extends Animal{
   void eat(){
        System.out.println("MONKEY IS EATING FOOD");
    }
    void display(){
        super.eat();  // calls parent mthod;
        eat();
    }
}

public class inheritance{
    public static void main(String[] inheritance){
        monkey m = new monkey();
        m.display();      
    }
}
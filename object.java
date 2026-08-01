// class marker{    
//     String color;    // object.
//     String brand;
//     int size;

//     void write(){
//         System.out.print("Writing");
//     }
//     void open(){
//         System.out.print("Opening");
//     }
//     void close(){
//         System.out.print("closing");
//     }
// }



// public class object {
//     public static void main(String[] args){
//      marker m = new marker();
//      m.color = "Black/White";   // giving values to object.
//      m.brand = "Luxor";
//      m.size = 20;


//      marker p = new marker();
//      p.color = "red";
//      p.brand = "promax";
//      p.size = 50;


//      System.out.print(m.color);
//     }
// }




// class Car{
//     String name;
//     String color;
//     int size;


//     Car(String c,String b, String s){
//         System.out.println("constructor called");
//     }


//     void start(){
//         System.out.println("car is starting");
//     }
//     void stop(){
//         System.out.println("car is stopped");
//     }
//     void horn(){
//         System.out.println("blow horn");
//     }
// }

// public class object{
//     public static void main(String[] args){
//         Car c1 = new Car();
//         c1.name = "BMW";
//         c1.color = "black";
//         c1.size = 100;

//         Car c2 = new Car();
//         c2.name = "Nano";
//         c2.color = "yellow";
//         c2.size = 40;

//         c1.start();
//         c2.stop();
//     }
// }




class Shop{
    String food;
    String brand;
    int price;
    int quantity;

    Shop(){
        System.out.println("Constructor worked");
    }

    Shop(String food , String brand , int price , int quantity){
        this.food = food;
        this.brand = brand;
        this.price = price;
        this.quantity = quantity;
    }
    void displayResults(){
        System.out.println("FOOD: " + food);
        System.out.println("BRAND: " + brand);
        System.out.println("PRICE: " + price);
        System.out.println("QUANTITY: " + quantity);
        System.out.println("PARAMETERIZED CONSTRUCTOR WORKED");
    }
    void shopOpen(){
        System.out.println("Shop is opened");
    }
    void work(){
        System.out.println("Shop has alot of customers");
    }
    void close(){
        System.out.println("Shop is closed now");
    }

}

public class object{
    public static void main(String[] args){
    //  Shop s = new Shop();
    //  s.food = "Bread";
    //  s.brand = "Bonn";
    //  s.price = 35;
    //  s.quantity = 2;

    //  Shop s2 = new Shop();
    //  s2.food = "Coffee";
    //  s2.brand = "Nestle";
    //  s2.price = 100;
    //  s2.quantity = 1;

    //  System.out.println(s.food);
    //  System.out.println(s2.food);

    // s.shopOpen();
    // s2.work();



    Shop shop = new Shop("Bread","bonn",40,1);
    Shop shopNew = new Shop("chips","haldiram",20,2);
    Shop shop2 = new Shop();
    shop.displayResults();
    shopNew.displayResults();
    shop2.shopOpen();
    shop2.work();   
 }
}

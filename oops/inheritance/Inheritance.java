public class Inheritance{
    public static void main(String args[]){
        Dog d=new Dog();
        d.eats();
        d.breathe();
        d.legs=4;
        System.out.println(d.legs);
    }


}

class Animal{
    String color;

    void eats(){
        System.out.println("eats");
    }

    void breathe(){
        System.out.println("breathe");
    }
}
class Mammal extends Animal{
    int legs;
}
class Dog extends Mammal{
    void breed(){
        System.out.println("German shephard");
    }
    void sound(){
        System.out.println("barks");
    }
}
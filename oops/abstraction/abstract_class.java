public class abstract_class{
    public static void main(String args[]){
        horse H = new horse();
        H.eats();
        H.walk();
        System.out.println(H.color);

        duck d=new duck();
        d.eats();
        d.walk();
    }

}
abstract class Animal{ //abstract class: cant have its own object
    String color;
    void eats(){
        System.out.println("eats");
    }

    abstract void walk(); //abstract method with no implementation
 
    Animal(){  //abstract class can haveconstrctor
        color="brown";
    }
}

class horse extends Animal{
    void walk(){
        System.out.println("has 4 legs");
    }
    void changecolor(){
        color="darkbrown";
    }

    
}

class duck extends Animal{
    void walk(){
        System.out.println("has 2 legs");
    }
    void changecolor(){
        color="white";
    }
}
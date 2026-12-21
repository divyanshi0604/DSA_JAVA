public class method_overiding{
    public static void main(String args[]){
        cow c= new cow();
        c.eats();
    }
}
class Animal{
    void eats(){
        System.out.println("eatss anything");
    }
}
class cow extends Animal{
    void eats(){
        System.out.println("eatss grass");
    }
}
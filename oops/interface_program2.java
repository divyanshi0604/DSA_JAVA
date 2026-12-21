public class interface_program2{
    bear b=new bear();
    b.eats();CCCCCCCCCCCCCCACC ZRGZ
}

interface carnivore{
    void eats();
}

interface herbivore{
    void eats();
}

class bear implements carnivore, herbivore{
    public void eats(){
        System.out.println("bear is carnivore");
    }
}
public class Getter_Setter{
    public static void main(String args[]){
    Pen p1=new Pen(); //created a pen object p1
        p1.SetColor("blue");
        System.out.println(p1.getcolor());
        p1.SetTip(5);
        System.out.println(p1.gettip());
}
}
class Pen{

    private String color;
    private int tip;

    String getcolor(){                //getter (returns value)
        return this.color; 
    }

    int gettip(){
        return this.tip;              //getter (returns value)
    }

    //functions
    void SetColor(String newcolor){  //Setter (modifies value)
        color=newcolor;
    }
    void SetTip(int newTip){     //Setter (modifies value)
        tip=newTip;
    
    }
}

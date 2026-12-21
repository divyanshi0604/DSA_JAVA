public class OOPS{
    public static void main(String args[]){
        //constructor
        Pen p1=new Pen(); //created a pen object p1
        p1.setColor("blue");
        System.out.println(p1.color);
        p1.SetTip(5);
        System.out.println(p1.tip);


        BankAcc myacc=new BankAcc();
        myacc.Username="Divyanshi";
        // myacc.password="Di789yanshi";   this will give error as password is private and cant be accesed in another class

        myacc.Setpassword("abhsgugs90"); //setting password by calling public function


    }

}

class BankAcc{
    public String Username;
    private String password;

    public void Setpassword(String pwd){
        password=pwd;
    }
}
class Pen{

    String color;
    int tip;

    //functions
    void setColor(String newcolor){
        color=newcolor;
    }

    void SetTip(int newTip){
        tip=newTip;
    }
    
}
//another class
class Student{
    String name;
    int age;
    float percentage;

    //function
    void Calpercentage(int phy, int chem, int math){
        percentage=(phy+chem+math)/3;
    }
}
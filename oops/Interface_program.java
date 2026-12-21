public class Interface_program{
    public static void main(String args[]){
    cricket c=new cricket();
    c.players();
}}

interface game{
    void players();   //abstract and public & withou implementation by default
}

class chess implements game{
    public void players(){  //we need to wite public or the function will be tken as default as in interface
        System.out.println("there are 2 players");
    }
}

class cricket implements game{
    public void players(){
        System.out.println("there are 11 players");
    }
}
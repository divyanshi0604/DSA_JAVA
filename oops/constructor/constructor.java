public class constructor{
    public static void main(String args[]){
        student s=new student();
        
        student s1=new student("Divyanshi");
        System.out.println(s1.name);
        student s2=new student(12);
        System.out.println(s2.age);
    }
}

class student{
    String name;
    int age;
    student(){
        System.out.println("calling a constructor");
    }
    student(String name ){    //constructor name same as of class name
        this.name=name;
    }

    student(int age){
        this.age=age;
    }
}
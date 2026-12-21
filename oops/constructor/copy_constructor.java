public class copy_constructor{
    public static void main(String args[]){
        student s1=new student();
        s1.name ="divya";
        s1.age = 10;
        s1.password="abcde";
        s1.marks[0]= 67;
        s1.marks[1]=89;
        s1.marks[2]=90;

        student s2=new student(s1);
        s2.password="hijkl";
        s1.marks[1]=100;  //change done in S1
        for(int i=0; i<3; i++){
            System.out.println(s2.marks[i]);
        }

    }}

class student{
    String name;
    int age;
    String password;
    int marks[];

    //shallow copy constructor: changes reflect in OP
    // student(student s1){
    //     marks=new int[3];
    //     this.name=s1.name;
    //     this.age=s1.age;
    //     this.marks=s1.marks;

    // }

    //deep copy constructor: changes dont reflect in OP
    student(student s1){
        marks=new int[3];
        this.name=s1.name;
        this.age=s1.age;
        for(int i=0; i<marks.length; i++){
            this.marks[i]=s1.marks[i];
        }
    }

    student(){
        marks=new int[3];
        System.out.println("calling constructor");

    }
    

}
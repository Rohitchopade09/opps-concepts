class Pen{
    String color;
    String type;
    public void write(){
        System.out.println("writing something");
    }
    public void printColor(){
        System.out.println(this.color);
    }
}
class Student{
    String name;
    int age;
    public void printName(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
    Student(String name,int age){
        this.name=name;
        this.age=age;
    }

}
public class Main{
    public static void main(String args []){
        Pen pen1=new Pen();
        pen1.color="blue";
        pen1.type="gel";
        Pen pen2=new Pen();
        pen2.color="black";
        pen2.type="ballpen";
        pen1.printColor();
        pen2.printColor();
        Student stud1=new Student("aman",20);
        Student stud2=new Student("sonu",45);
       // stud1.name="pirti";
       // stud1.age=22;
       // stud2.name="shiv";
       // stud2.age=30;
        stud1.printName();
        stud2.printName();



    }
}
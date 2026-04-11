//cosntructor with same variable



import java.util.*;

public class Studentt{

    int  rollno;
    String name;

      Studentt(int rollno,String name){

        this.rollno=rollno;
        this.name=name;

    }  

    void display(){
        System.out.println(rollno +""+name);
        

    }
    public static void main (String[] args){
        Studentt s1 = new Studentt(7,":harshad");
        Studentt s2 = new Studentt(10, ":messi");
    

        s1.display();
        s2.display();
    }
}
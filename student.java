public class student{
    int rollno;
    String name;
    double marks;

    void displayDetails(){
        System.out.println("name:"+ ""+ name );
        System.out.println("rollno:" +""+rollno );
        System.out.println("marks:" + ""+ marks);
    }  
    public static void main(String[] args){

        student s1 = new student();

        s1.rollno=69;
        s1.name="Harshad";
     
       s1.marks=75.5;
       s1.displayDetails();  
    }

}
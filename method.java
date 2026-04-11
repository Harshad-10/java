public class method{

    public static int add(int a , int b){
        return  a+b;
    }

    public static int subtract (int a, int b){
        return  a-b;
    }
    public static int multiplication(int a , int b){
        return  a*b;

    }
    public static int divide(int a , int b){
        return  a/b;
    } 
    public static void main(String[] args){
        int a =5;
        int b =4;

        System.out.println("addition:" + add(a,b));
        System.out.println("subtraction:"+subtract(a,b));
        System.out.println("multiplication:"+multiplication(a,b));
        System.out.println("division:"+divide(a,b));

    }


}
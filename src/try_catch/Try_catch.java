package try_catch;

public class Try_catch {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        try {
            int res=a/b;
            System.out.println(res);
        }
        catch(ArithmeticException e){
            System.out.println("Error: Division by zero is not allowed");
        }
    }
}

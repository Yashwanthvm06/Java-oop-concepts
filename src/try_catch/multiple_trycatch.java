package try_catch;

public class multiple_trycatch {
    public static void main(String[] args) {
        int []arr={0,0,0,0,0};
        int a=10;
        try{
            for (int j : arr) {
                int res = a / j;
                System.out.println(res);
            }
            arr[arr.length+1]=10;
        }
        catch(ArithmeticException e){
            System.out.println("Error: Division by zero is not allowed");
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Array length is more than its");
        }
        catch(Exception e)
        {
            System.out.println("dont code with error bro");
        }
    }
}

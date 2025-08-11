package try_catch;

public class Nested_try_catch {
    public static void main(String[] args) {
        int []arr={10,0,5};
        try{
            try{
              for(int i:arr){
                  int res=i/0;
                  System.out.println("res");
              }
            }
            catch(ArithmeticException e)
            {
                System.out.println("Error: Division by zero is not allowed and  "+e);
            }
            arr[arr.length+1]=10;
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Array size is more than that of array and  "+ e);
        }
        finally {
            System.out.println("Don't make error in code bro");
        }
    }
}

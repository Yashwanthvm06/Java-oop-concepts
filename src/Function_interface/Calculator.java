package Function_interface;
@FunctionalInterface
public interface Calculator {
int calculate(int a,int b);
default void run(){
    System.out.println("Run the calculator with methods as lambda expression ");
}
}

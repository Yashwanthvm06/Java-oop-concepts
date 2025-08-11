package Number_filter;
@FunctionalInterface
public interface NumberFilter {
boolean filter(int n);
default void display(){
    System.out.println("This is a number filter");
}

}

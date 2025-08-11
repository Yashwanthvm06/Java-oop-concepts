package constructor_chaining;

public class Employee extends Person{
    int eid;
Employee(String na,int a,int ed){
super(na,a);
this.eid=ed;
    System.out.println("Employee Constructor: ID = "+eid);
}

}

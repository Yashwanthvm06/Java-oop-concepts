package oops;

class student {
    int roll = 0;
    String name = "null";
    float marks = 00.00f;

    //constructor
    //here this will be replaced by stu1
//    student(){
//        this.roll = 0;
//        this.name = "null";
//        this.marks = 0.0f;
//    }
    //here this will be replaced by stu2
    student(int rno, String name, float mks) {
        this.roll = rno;//******(this will replace the reference variable of the object created)*****
        this.name = name;
        this.marks = mks;
    }

    //to call another constructor from another one
    //constructor chaining also called and also first if we call any object without any arguments it
    //would come here and go to the 3 argument constructor
    student() {
        this(13, "Yash", 100.0f);
    }

    void display() {
        System.out.println("rno:" + this.roll + " " + "name:" + this.name + " " + "marks:" + this.marks);
    }
}

class Java_Basic
{
    void set_values()
    {
        String name = "Karthik Rastogi";
        int n = 87;
        float f = 9.2f;
        double d = 7.8; 
        boolean bo = true;
        char c = 'A';  
        display(name,n,f,d,bo,c);
    }

    void display(String name,int n,float f, double d,boolean bo,char c)
    {
        System.out.println("Name is :" +name);
        System.out.println("Roll Number is :"+n);
        System.out.println("CGPA is :"+f);
        System.out.println("Roll Number is :"+d);
        System.out.println("Is Student present ? "+bo);
        System.out.println("Grade is :"+c);
    }

    void arithmetic()
    {
        int s1 = 1 + 2; 
        int s2 = 1 % 2; 
        int s3 = 1 - 2; 
        int s4 = 1 * 2; 
        int s5 = 1 / 2; 
        System.out.println("Addition is :"+s1);
        System.out.println("Modulas is :"+s2);
        System.out.println("Subtraction is :"+s3);
        System.out.println("Multiplication is :"+s4);
        System.out.println("Division is :"+s5);
    }

    void assignment_arithmetic()
    {
        int s1 = 10;
        System.out.println("Assignment is :"+s1);
        s1 += 10;
        System.out.println("Assignment Addition is :"+s1);
        s1 -= 10;
        System.out.println("Assignmeny Subtraction is :"+s1);
        s1 *= 10;
        System.out.println("Assignment Multiplication is :"+s1);
        s1 /= 10;
        System.out.println("Assignment Division is :"+s1);
    }

    void relational()
    {
        boolean bo1 = 10 < 20; // a Less than b
        System.out.println(bo1);
        boolean bo2 = 10 > 20; // a Greater than b
        System.out.println(bo2);
        boolean bo3 = 10 <= 20; // a Less than equal to b
        System.out.println(bo3);
        boolean bo4 = 10 >= 20; // a Greater than equal to b
        System.out.println(bo4);
        boolean bo5 = 10 == 20; // a Equal to b
        System.out.println(bo5);
        boolean bo6 = 10 != 20; // a Not Equal to b
        System.out.println(bo6);
    }

    void logical()
    {
        int a = 10;
        int b = 20;
        int c = 10;
        boolean bo1 = (a==c && a!=b);// Logical AND 
        System.out.println(bo1);
        boolean bo2 = (a==c || a==b);// Logical OR
        System.out.println(bo2);
        boolean bo3 = !(a==b && a==c);// Logical NOT
        System.out.println(bo3);
    }
    void unary()
    {

        int n = 10;
        System.out.println(n);
        n++;// Increment 
        System.out.println(n);
        n--;// Decrement
        System.out.println(n);
    }

    void conditional()
    {
        int a  = 10;
        int b = 20;
        int c = 10;
        String ans1 = (a == c) ? "True" : "False"; //Ternary or Conditional
        String ans2 = (a == b) ? "True" : "False";
        System.out.println(ans1);
        System.out.println(ans2);
    }

    void instance_of(Object obj)
    {
        if(obj instanceof Integer)
            System.out.println("It is the instance of Interger");
        else if (obj instanceof Float)
            System.out.println("It is the instance of Float");
        else if (obj instanceof String)
            System.out.println("It is the instance of String");
        else 
            System.out.println("It is not instance of Integer or Float or String");
    }

    void increment_and_decrement()
    { 
        int n = 10;
        System.out.println(n);
        n++;// Post Increment
        System.out.println(n);
        ++n;// Pre Increment
        System.out.println(n);
        n--;// Post Decrement
        System.out.println(n);
        --n;// Pre Decrement
        System.out.println(n);
    }

    void bitwise() 
    {
        int a = 10;
        int b = 20;
        System.out.println("a & b = " + (a & b));// Bitwise AND
        System.out.println("a | b = " + (a | b));// Bitwise OR
        System.out.println("a ^ b = " + (a ^ b));// Bitwise XOR
        System.out.println("~a = " + (~a));// Bitwise NOT
        System.out.println("a << 2 = " + (a << 2));// Bitwise Left Shift
        System.out.println("a >> 2 = " + (a >> 2));// Bitwise Right Shift
    }


        public static void main(String[] args) {
            Java_Basic obj = new Java_Basic();
            obj.set_values();
            obj.arithmetic();
            obj.assignment_arithmetic();
            obj.relational();
            obj.logical();
            obj.unary();
            obj.conditional();
            obj.instance_of(10);
            obj.instance_of(10.77f);
            obj.instance_of("Hello");
            obj.increment_and_decrement();
            obj.bitwise();
    }
}


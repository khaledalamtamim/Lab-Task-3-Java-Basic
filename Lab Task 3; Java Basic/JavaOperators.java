public class JavaOperators {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        System.out.println(a + b); // Addition
        System.out.println(a - b); // Subtraction
        System.out.println(a * b); // Multiplication
        System.out.println(a / b); // Division

        a+=5;
        System.out.println(a);

        System.out.println(a > b);
        System.out.println(a == b);

        boolean x = true;
        boolean y = false;

        System.out.println(x && y); // Logical AND
        System.out.println(x || y); // Logical OR
        System.out.println(!x);      // Logical NOT
    }
}

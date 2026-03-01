public class RelationalLogicalOperators {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        // Relational Operators
        System.out.println("Relational Operators:");
        System.out.println("a > b : " + (a > b));
        System.out.println("a < b : " + (a < b));
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a >= b : " + (a >= b));
        System.out.println("a <= b : " + (a <= b));

        // Logical Operators
        System.out.println("\nLogical Operators:");
        System.out.println("(a > 5 && b > 5) : " + (a > 5 && b > 5));
        System.out.println("(a > 5 || b > 5) : " + (a > 5 || b > 5));
        System.out.println("!(a > b) : " + !(a > b));
    }
}
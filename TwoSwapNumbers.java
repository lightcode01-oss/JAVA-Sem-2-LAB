public class TwoSwapNumbers {
    public static void main(String[] args) {

        
        int x = 15;
        int y = 20;

        System.out.println("\nBefore Swapping (Without Third Variable):");
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        x = x + y;
        y = x - y;
        x = x - y;

        System.out.println("After Swapping:");
        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
}
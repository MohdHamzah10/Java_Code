public class Week10Q2 {

    public static void minMaxAdd(int a, int b) {
        int min = Math.min(a, b);
        int max = Math.max(a, b);
        int sum = a + b;
        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
        System.out.println("Addition: " + sum);
    }

    public static void minMaxAdd(double a, double b) {
        double min = Math.min(a, b);
        double max = Math.max(a, b);
        double sum = a + b;
        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
        System.out.println("Addition: " + sum);
    }

    public static void minMaxAdd(char a, char b) {
        int min = Math.min(a, b);
        int max = Math.max(a, b);
        int sum = a + b;
        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
        System.out.println("Addition: " + sum);
    }

    public static void main(String[] args) {
        minMaxAdd(5, 10);
        minMaxAdd(3.5, 7.8);
        minMaxAdd('A', 'Z');
    }
}
public class Hello_App {
    public static void main(String[] args) {
        // Check if an argument was actually provided
        if (args.length > 0) {
            String name = args[0];
            System.out.println("Hello, " + name + "!");
        } else {
            // Fallback if no name is provided
            System.out.println("Hello World!");
        }
    }
}
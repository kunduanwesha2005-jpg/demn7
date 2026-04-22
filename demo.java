public class HelloApp {
    public static void main(String[] args) {

        // Default name is "World"
        String names = "World";

        // If arguments are provided, join them using String.join()
        if (args.length > 0) {
            names = String.join(", ", args);
        }

        System.out.println("Hello, " + names + "!");
    }
}
public class HelloApp {
    public static void main(String[] args) {
        String message;

        if (args.length > 0) {
            // Join all names with comma and space
            StringBuilder names = new StringBuilder();

            for (int i = 0; i < args.length; i++) {
                names.append(args[i]);
                if (i < args.length - 1) {
                    names.append(", ");
                }
            }

            message = "Hello, " + names.toString() + "!";
        } else {
            // Default message
            message = "Hello, World!";
        }

        System.out.println(message);
    }
}
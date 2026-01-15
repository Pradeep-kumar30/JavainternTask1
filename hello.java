public class hello {


    public static void main(String[] args) {

        System.out.println("Hello, Java Developer Internship!");

               if (args.length > 0) {
            System.out.println("Command-line arguments:");
            for (int i = 0; i < args.length; i++) {
                System.out.println("Arg " + i + ": " + args[i]);
            }
        } else {
            System.out.println("No command-line arguments provided.");
        }
    }
}

/**
* HelloApp UC4 A simple Java application that greets multiple users by name if
* provided as command-line arguments, or defaults to greeting "World" if no names are given.
* 
* UC4: Greet Multiple Users using Command-Line Arguments
*
* If names are provided:
*   Hello, name1, name2, name3!
*
* If no names are provided:
*   Hello, World!
*
* @author Developer
* @version 4.0
* 
*/

public class HelloApp {

    public static void main(String[] args) {

        String name = "World"; // default value

        if (args.length > 0) {

            StringBuilder nameBuilder = new StringBuilder();

            for (int i = 0; i < args.length; i++) {
                nameBuilder.append(args[i]);

                if (i < args.length - 1) {
                    nameBuilder.append(", ");
                }
            }
            name = nameBuilder.toString();
        }

        System.out.println("Hello, " + name + "!");
    }
}
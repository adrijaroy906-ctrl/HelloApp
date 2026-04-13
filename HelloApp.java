/**
 * HelloApp.java
 *
 * UC6: Display "Hello" with Multiple Command-Line Arguments
 * using substring to remove trailing delimiter
 *
 * If names are provided:
 *   Hello, name1, name2, name3!
 *
 * If no names are provided:
 *   Hello, World!
 *
 * @author Developer
 * @version 6.0
 */

public class HelloApp {

    public static void main(String[] args) {

        String name = "World"; // default value

        // If arguments are provided
        if (args.length > 0) {

            StringBuilder nameBuilder = new StringBuilder();

            // Add all names with comma
            for (String n : args) {
                nameBuilder.append(n).append(", ");
            }

            // Remove last ", "
            if (nameBuilder.length() > 0) {
                name = nameBuilder.substring(0, nameBuilder.length() - 2);
            }
        }

        // Output
        System.out.println("Hello, " + name + "!");
    }
}

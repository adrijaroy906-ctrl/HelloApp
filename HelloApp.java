/**
 * HelloApp.java
 *
 * UC5: Display "Hello" with Multiple Command-Line Arguments
 * using Enhanced For Loop or Default Message
 *
 * If names are provided:
 *   Hello, name1, name2, name3!
 *
 * If no names are provided:
 *   Hello, World!
 *
 * @author Developer
 * @version 5.0
 */

public class HelloApp {

    public static void main(String[] args) {

        String name = "World"; // default value

        // If arguments are provided
        if (args.length > 0) {

            StringBuilder nameBuilder = new StringBuilder();
            boolean first = true;

            for (String n : args) {

                if (!first) {
                    nameBuilder.append(", ");
                }

                nameBuilder.append(n);
                first = false;
            }

            name = nameBuilder.toString();
        }

        System.out.println("Hello, " + name + "!");
    }
}

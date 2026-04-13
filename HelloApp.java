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

        String name = "World"; // default

        if (args.length > 0) {

            StringBuilder nameBuilder = new StringBuilder();

            for (String n : args) {
                nameBuilder.append(n).append(", ");
            }

            name = nameBuilder.substring(0, nameBuilder.length() - 2);
        }

        System.out.println("Hello, " + name + "!");
    }
}

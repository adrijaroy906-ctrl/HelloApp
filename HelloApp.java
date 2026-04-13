/**
 * HelloApp.java
 * UC7:Display "Hello" with Multiple Command-Line 
 * Arguments using String.join() Method or Default Message
 * 
 *
 * @author Developer
 * @version 7.0 
 */

public class HelloApp {

    public static void main(String[] args) {

        String name = "World"; // default

        if (args.length > 0) {
            name = String.join(", ", args);
        }

        System.out.println("Hello, " + name + "!");
    }
}

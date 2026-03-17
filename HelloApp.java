/**
* HelloApp.java-A simple Java application that greets the user by name if
* provided as a command-line argument,or defaults to greeting "World" if no name is given
* given. This use case demonstrates how to handle optional command-line arguments and 
* provide default values in Java.
* 
* UC3: Provide a default value if no argument is passed
*
* If a name is provided → Hello, Name!
* If no name is provided → Hello, World!
*
* @author Developer
* @version 3.0
*
* 
*/

public class HelloApp {

    public static void main(String[] args) {

        // Default name
        String name = "World";

        // Check if command-line argument exists
        if (args.length > 0) {
            name = args[0];
        }

        // Display greeting
        System.out.println("Hello, " + name + "!");
    }
}

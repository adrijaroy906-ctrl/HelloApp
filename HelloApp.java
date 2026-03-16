/**
* HelloApp.java-A simple Java application that extends the functionality of
* HelloAppUC1 by accepting a user's name as a command-line argument and displaying a personalized greeting.
* 
* UC 2: Display User Name The application should accept a user's name as 
* a command-line argument and display a personalized greeting.
*
*
* @author Developer Name
* @version 2.0
*/

public class HelloApp {

   
    public static void main(String[] args){
		 if (args.length > 0) {
           String name = args[0];
		   System.out.println("Hello, " + name + "!");

        } else {

            
            System.out.println("Please provide a name as a command-line argument.");

        }
	}
}


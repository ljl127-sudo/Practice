import java.util.Scanner;

public class IAm {

    private static final Scanner keyboard = new Scanner(System.in);

    public static void main(String[] args){

        System.out.println("WEEK 10 - LAB 7 I AM......");
        System.out.println("Please enter sectences, . to end");

        String userInput = keyboard.nextLine();
        String outputQualities = "";
        String quality;


        while(userInput.charAt(userInput.length()-1) != '.'){

            userInput = keyboard.nextLine();

            if (userInput.startsWith("I am")){

                quality = userInput.substring(5);

                outputQualities += quality + ", ";

            }//end of if
        }//end of while loop

        System.out.println("The believed qualities are " + outputQualities);




    }//end of main method
}// end IAm class
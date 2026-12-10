//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;

public class Main {

    // Chatbot response method
    public static String getResponse(String message) {

        String input = message.trim().toLowerCase();

        if (input.isEmpty()) {
            return "Please enter something.";
        }
        else if (input.contains("hello") || input.contains("hi")) {
            return "Hello! Welcome to Java AI Chatbot. How can I help you?";
        }
        else if (input.contains("how are you")) {
            return "I am fine! Thank you for asking.";
        }
        else if (input.contains("java")) {
            return "Java is an object-oriented programming language.";
        }
        else if (input.contains("python")) {
            return "Python is a popular programming language.";
        }
        else if (input.contains("sql")) {
            return "SQL is used to manage and retrieve database information.";
        }
        else if (input.contains("college")) {
            return "College is a place where students learn and grow.";
        }
        else if (input.contains("computer")) {
            return "A computer is an electronic device that processes data.";
        }
        else if (input.contains("date")) {
            return "Today's date is " + LocalDate.now();
        }
        else if (input.contains("time")) {
            return "Current time is " + LocalTime.now();
        }
        else if (input.contains("help")) {
            return "You can ask me about Java, Python, SQL, college, date and time.";
        }
        else if (input.contains("bye")) {
            return "Goodbye! Have a nice day.";
        }
        else {
            return "Sorry, I don't understand. Please try another question.";
        }
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Java AI Chatbot!");
        System.out.println("Type help to see my features.");
        System.out.println("Type bye to exit.");

        while (true) {

            System.out.print("\nYou: ");

            String message = sc.nextLine();

            String response = getResponse(message);

            System.out.println("Bot: " + response);

            if (message.trim().equalsIgnoreCase("bye")) {
                break;
            }
        }

        sc.close();
    }
}


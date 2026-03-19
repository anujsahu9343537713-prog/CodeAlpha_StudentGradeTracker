import java.util.Scanner;

public class SimpleChatBot {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Chatbot: Hello! I am your assistant. Ask me anything.");
        
        while (true) {
            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();

            if (input.contains("hello") || input.contains("hi")) {
                System.out.println("Chatbot: Hello! How can I help you?");
            }
            else if (input.contains("how are you")) {
                System.out.println("Chatbot: I am doing great! Thank you.");
            }
            else if (input.contains("your name")) {
                System.out.println("Chatbot: I am CodeAlpha Java Chatbot!");
            }
            else if (input.contains("bye")) {
                System.out.println("Chatbot: Goodbye! Have a great day.");
                break;
            }
            else {
                System.out.println("Chatbot: Sorry, I don't understand that.");
            }
        }
    }
                }

import java.util.Scanner;

public class Greetings17 {

    public static String getGreetingReciptient (){
        Scanner input = new Scanner(System.in);
        System.out.print("Input the name of people you want to greet  :");
        String reciptientName = input.nextLine();
        input.close();
        return reciptientName;
    }

    public static void main(String[] args) {
        String name = getGreetingReciptient();
        System.out.println("Thank you " + name + " may the force be with you");
    }
    
}

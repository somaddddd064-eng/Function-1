import java.util.Scanner;

public class ExpressingGratitude17 {
    

    public static String getGreetingRecipient() {
        Scanner input = new Scanner(System.in);
        System.out.print("Input the name of people you want to greet  :");
        String reciptientName = input.nextLine();
        input.close();
        return reciptientName;
    }

    public static void sayThankyou(){
        String name = getGreetingRecipient();
        System.out.println("Thank you " + name + " for being yhe best teacher in the world!!.\n" +
        "You inspired in me a love for learning and made me feel i like could ask you anything");
    }

    public static void sayAdditionalGreetings(String greeting){
        System.out.println(greeting);
        
    }

    public static void main(String[] args){
        sayThankyou();
        String expression = "Thank you... you all the best";
        sayAdditionalGreetings(expression);
    }
}

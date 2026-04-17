//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        Sedan mySedan = new Sedan("Toyota");

        System.out.println("\n\n---  Method Overriding ---");
        mySedan.accelerate();

        System.out.println("\n---  Method Overloading ---");
        mySedan.accelerate();

        mySedan.accelerate(120);
    }
}
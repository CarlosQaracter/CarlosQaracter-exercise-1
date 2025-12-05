
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        int a = 1; int b = 2; int c = 3;
        System.out.println("TestAdd = " + add(1, 2, 3));
    }
    
    public static int add (int a, int b, int c) {
        return a + b + c;
    }

}
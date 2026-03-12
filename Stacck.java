import java.util.Stack;
public class Stacck {
    public static void main(String[] args) 
    {

        Stack<String> animal = new Stack<>();
        animal.push("Dog");
        animal.push("Cat");
        animal.push("Cow");
        animal.push("Horse");
        System.out.println("Stack: " + animal);
        System.out.println(animal.peek());
        System.out.println(animal.pop());
        

    }
}

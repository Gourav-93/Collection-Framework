
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHeahhSet {
    public static void main(String[] args) {
        
        Set<Integer> s = new LinkedHashSet<>();
        s.add(20);
        s.add(200);
        s.add(2000);
        s.add(20000);
        s.add(200000);
        System.out.println(s);
        // Same Hashset jesa hi hai bass isme element order me aate hai 
    }
}


import java.util.HashSet;
import java.util.Set;

public class HashhSet {
    public static void main(String[] args) {
        
        Set<Integer> s = new HashSet<>();
        s.add(10);
        s.add(100);
        s.add(1000);
        s.add(10000);
        s.add(100000);
        s.remove(100);
        System.out.println(s.contains(10));
        System.out.println(s.isEmpty());
        System.out.println(s.size());
        System.out.println(s);
    }
}

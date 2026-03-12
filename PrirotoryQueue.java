
import java.util.PriorityQueue;
import java.util.Queue;

public class PrirotoryQueue {
    public static void main(String[] args) {
        
        Queue<Integer> p = new PriorityQueue<>();
        p.offer(100000);
        p.offer(10000);
        p.offer(1000);
        p.offer(100);
        p.offer(10);
        System.out.println(p);
        p.poll();
        System.out.println(p);

    }
}

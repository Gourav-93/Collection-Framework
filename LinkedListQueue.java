
import java.util.LinkedList;
import java.util.Queue;

public class LinkedListQueue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        {
            q.offer(20);
            q.offer(200);
            q.offer(2000);
            q.offer(20000);
            q.offer(200000);
            System.out.println(q);
            q.remove();
            System.out.println(q.peek());
            System.out.println(q);
        }
    }
}

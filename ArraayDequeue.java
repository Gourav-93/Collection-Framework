
import java.util.ArrayDeque;

public class ArraayDequeue {
    public static void main(String[] args) {
        
        ArrayDeque<Integer> ad = new ArrayDeque<>();
        ad.offer(40);
        ad.offer(60);
        ad.offer(80);
        ad.offer(100);
        ad.offer(120);
        ad.offerFirst(20);
        ad.offerLast(200);
        System.out.println(ad);
        System.out.println(ad.peek());
        System.out.println(ad.peekFirst());
        System.out.println(ad.peekLast());
        System.out.println(ad.poll());
        System.out.println(ad.pollFirst());
        System.out.println(ad.pollLast());
    }
}


import java.util.*;

class Main{

    static void main() {
        Queue<Integer> q = new LinkedList<Integer>();

        q.offer(3);
        q.offer(4);
        q.offer(1);
        q.offer(7);
        q.offer(8);

        System.out.println(q);
        q.poll();
        System.out.println(q);

        System.out.println(q.peek());
        System.out.println(q.isEmpty());
        System.out.println(q.size());
        System.out.println(q.contains(1));
    }
}
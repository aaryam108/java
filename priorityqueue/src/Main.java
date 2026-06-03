import java.util.*;

class Main{

    static void main() {


//
//        Queue<Integer> q = new LinkedList<>();
//
//        q.offer(3);
//        q.offer(4);
//        q.offer(1);
//        q.offer(2);
//        q.offer(6);
//
//
//
//        while (!q.isEmpty())
//        {
//            System.out.println(q.poll()) ;
//        }

        //...

        Queue<Integer> q = new PriorityQueue<>();
        q.offer(3);
        q.offer(4);
        q.offer(1);
        q.offer(2);
        q.offer(6);

        while(!q.isEmpty())
        {
            System.out.println(q.poll()); // pops according to priority (less first)
        }

        //Queue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());
    }
}
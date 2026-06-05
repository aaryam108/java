import java.util.LinkedList;

class Main{
    static void main() {


        LinkedList<Integer> l = new LinkedList<>();


        l.offer(40);
        l.offer(51);
        l.offer(14);
        l.offer(34);
        l.offer(43);


        System.out.println(l);

        l.poll();

        System.out.println(l);

        l.add(2, 33);

        System.out.println(l);

        l.remove(2);

        System.out.println(l);

        System.out.println(l.peekFirst());
        System.out.println(l.peekLast());

        l.addFirst(1);
        l.addLast(100);
        System.out.println(l);
    }
}

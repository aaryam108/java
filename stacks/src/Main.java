
import java.util.*;


class Main{


    static void main() {
        System.out.println("stacks");


        Stack<Integer> st = new Stack<>();

        st.push(3);
        st.push(5);
        st.push(1);
        st.push(7);
        st.push(4);

        System.out.println(st);

        st.pop(); // removes the topmost element from the stack

        System.out.println(st);

        System.out.println(st.peek()); // top element
        System.out.println(st.search(5));

    }
}
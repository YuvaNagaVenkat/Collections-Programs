import java.util.*;
import java.util.Comparator;
public class QueueInterfaceExamples {
  static void QueueExamples(){
    LinkedList<Integer> q=new LinkedList<>();
    q.offer(1);
    q.offer(2);
    q.offer(3);
    System.out.println(q);
    System.out.println(q.peek());//return null when queue is empty
    System.out.println(q.element());//gives error when queue is empty
    System.out.println(q.poll());//return null when queue is empty
    System.out.println(q.remove());//gives error when queue is empty
    System.out.println(q.isEmpty());
    System.out.println(q);

  }
  static void PriorityQueueExamples(){
    //PriorityQueue<Integer> pq=new PriorityQueue<>();//min pq
    PriorityQueue<Integer> pq=new PriorityQueue<>(Comparator.reverseOrder());//max pq
    pq.offer(10);
    pq.offer(20);//by using add method also we can add
    pq.offer(1);
    System.out.println(pq);//by default min pq minimum element would come first..
    System.out.println(pq.peek());//Gurantee - top most priority element will be processes first order can be anything
    System.out.println(pq.poll());
    System.out.println(pq.peek());
    System.out.println(pq);
  }
  static void DequeExamples(){
    Deque<Integer> dq=new ArrayDeque<>();//manam Deque place lo ArrayDeque ani kuda ryochu
    // ArrayDeque<Integer> dq=new ArrayDeque<>();Also Accepted

    dq.addFirst(1);
    dq.addFirst(2);
    dq.addLast(3);
    dq.addLast(4);
    System.out.println(dq);
    System.out.println(dq.pollFirst());
    System.out.println(dq.pollLast());
    System.out.println(dq);
  }
  public static void main(String[] args) {
    QueueExamples();
    System.out.println();
    PriorityQueueExamples();
    System.out.println();
    DequeExamples();
  }
}

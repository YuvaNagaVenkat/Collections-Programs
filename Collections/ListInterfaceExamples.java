import java.util.*;
public class ListInterfaceExamples{
  public static void ArrayListExamples(){
    ArrayList<Integer> a=new ArrayList<>();
    a.add(1);
    a.add(2);
    a.add(3);
    System.out.println(a);
    a.set(1,100);//0 based indexing..
    System.out.println(a);
    System.out.println(a.contains(100));

  }
  public static void LinkedListExamples(){
    LinkedList<Integer> l=new LinkedList<>();
    l.add(1);
    l.add(2);
    l.add(3);
    System.out.println(l);
    l.set(1,100);
    System.out.println(l);
    System.out.println(l.contains(100));
  }
  static void StackExamples(){
    Stack<String> st=new Stack<>();
    st.push("PW");
    st.push("Skills");
    System.out.println(st);
    System.out.println(st.peek());
    System.out.println(st.pop());
    System.out.println(st.search("PW"));//Return index based on one based indexing
    System.out.println(st.empty());

  }
  public static void main(String[] args) {
    ArrayListExamples();
    System.out.println();
    LinkedListExamples();
    System.out.println();
    StackExamples();

  }
}
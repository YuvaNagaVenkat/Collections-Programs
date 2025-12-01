import java.util.*;
public class SetInterfaceExamples {
  static void SetExamples(){
    Set<Integer> st=new HashSet<>();//It is basic set.Just like set in python
    //Just like python it is unordered and does not allow duplicates
    st.add(1);
    st.add(2);
    st.add(3);
    System.out.println(st);
    st.add(1);
    st.add(1);
    st.add(2);
    st.add(48);
    st.add(15);
    System.out.println(st);
    st.remove(2);
    System.out.println(st.contains(2));
    System.out.println(st.size());
    // st.?
  }
  static void LinkedSetExamples(){
    LinkedHashSet<Integer> st=new LinkedHashSet<>();//same as set but it is ordered
    st.add(1);
    st.add(2);
    st.add(3);
    System.out.println(st);
    st.add(1);
    st.add(1);
    st.add(2);
    st.add(48);
    st.add(15);
    System.out.println(st);
    st.remove(2);
    System.out.println(st.contains(2));
    System.out.println(st.size());
  }
  static void TreeSetExamples(){
    TreeSet<Integer> st=new TreeSet<>();//same as set but it is sorted
    st.add(1);
    st.add(2);
    st.add(3);
    System.out.println(st);
    st.add(1);
    st.add(1);
    st.add(2);
    st.add(48);
    st.add(15);
    System.out.println(st);
    st.remove(2);
    System.out.println(st.contains(2));
    System.out.println(st.size());
  }
  
  public static void main(String[] args) {
    SetExamples();
    System.out.println();
    LinkedSetExamples();
    System.out.println();
    TreeSetExamples();
  }
}

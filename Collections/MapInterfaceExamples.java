import java.util.*;
public class MapInterfaceExamples{
  static void MapExamples(){
    Map<Integer,String> mp=new HashMap<>();//Here the Hashmap is unordered...
    mp.put(1,"Yuva");
    mp.put(3,"Naga");
    mp.put(2,"Venkat");
    mp.put(48,"HII");
    System.out.println(mp);
    System.out.println(mp.get(2));
    System.out.println(mp.containsKey(4));
    System.out.println(mp.containsValue("Yuva"));
    mp.put(1,"Yuvan");//over-rides the past value..
    System.out.println(mp);
    //If we dont want the over-riding we can use put if absent function..
    mp.putIfAbsent(1,"Yuva");//okavela key lekapothe petidhi vunte petatadu 
    System.out.println(mp);
    System.out.println(mp.entrySet());
    System.out.println(mp.keySet());
    System.out.println(mp.values());
    



    //Iterating over keys in a map
    for(Integer i:mp.keySet()){
      System.out.println(i);
    }
    //Iterating over values
    for(String i:mp.values()){
      System.out.println(i);
    }
    for(var i:mp.values()){//In java 10 we no need to mention the data type we mention var
      System.out.println(i);
    }
    //Iterate over key value mapping
    for(var e:mp.entrySet()){
      System.out.println(e.getKey());
      System.out.println(e.getValue());
      System.out.println(e);
    }
  }
  static void LinkedMapExamples(){
    Map<Integer,String> mp=new LinkedHashMap<>();//Here the LinkedHashmap is ordered...
    mp.put(1,"Yuva");
    mp.put(3,"Naga");
    mp.put(2,"Venkat");
    mp.put(48,"HII");
    System.out.println(mp);
    System.out.println(mp.get(2));
    System.out.println(mp.containsKey(4));
    System.out.println(mp.containsValue("Yuva"));
    mp.put(1,"Yuvan");//over-rides the past value..
    System.out.println(mp);
    //If we dont want the over-riding we can use put if absent function..
    mp.putIfAbsent(1,"Yuva");//okavela key lekapothe petidhi vunte petatadu 
    System.out.println(mp);
    System.out.println(mp.entrySet());
    System.out.println(mp.keySet());
    System.out.println(mp.values());
    



    //Iterating over keys in a map
    for(Integer i:mp.keySet()){
      System.out.println(i);
    }
    //Iterating over values
    for(String i:mp.values()){
      System.out.println(i);
    }
    for(var i:mp.values()){//In java 10 we no need to mention the data type we mention var
      System.out.println(i);
    }
    //Iterate over key value mapping
    for(var e:mp.entrySet()){
      System.out.println(e.getKey());
      System.out.println(e.getValue());
      System.out.println(e);
    }
  }
  static void TreeMapExamples(){
    Map<Integer,String> mp=new TreeMap<>();//Here the Treemap is sorted according to keys...
    mp.put(1,"Yuva");
    mp.put(3,"Naga");
    mp.put(2,"Venkat");
    mp.put(48,"HII");
    System.out.println(mp);
    System.out.println(mp.get(2));
    System.out.println(mp.containsKey(4));
    System.out.println(mp.containsValue("Yuva"));
    mp.put(1,"Yuvan");//over-rides the past value..
    System.out.println(mp);
    //If we dont want the over-riding we can use put if absent function..
    mp.putIfAbsent(1,"Yuva");//okavela key lekapothe petidhi vunte petatadu 
    System.out.println(mp);
    System.out.println(mp.entrySet());
    System.out.println(mp.keySet());
    System.out.println(mp.values());
    



    //Iterating over keys in a map
    for(Integer i:mp.keySet()){
      System.out.println(i);
    }
    //Iterating over values
    for(String i:mp.values()){
      System.out.println(i);
    }
    for(var i:mp.values()){//In java 10 we no need to mention the data type we mention var
      System.out.println(i);
    }
    //Iterate over key value mapping
    for(var e:mp.entrySet()){
      System.out.println(e.getKey());
      System.out.println(e.getValue());
      System.out.println(e);
    }
  }

  public static void main(String[] args) {
    // MapExamples();
    // System.out.println();
    // LinkedMapExamples();
    // System.out.println();
    // System.out.println();
    TreeMapExamples();
  }
}

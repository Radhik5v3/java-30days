import java.util.*;
public class arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
       list.add(10);
        list.add(20);
         list.add(30);
          list.add(40);
          System.out.println(list);
         int element = list.get(0);
          System.out.println(element);
          list.set(0,12);
          System.out.println(list);
          list.remove(3);
          System.out.println(list);
          System.err.println(list.size());
          list.contains(list);
          

}    
}

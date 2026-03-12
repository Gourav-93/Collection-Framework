
import java.util.ArrayList;

public class Arraylist {
    public static void main(String[] args) {

        ArrayList<String> al = new ArrayList<String>();
        al.add("Java");
        al.add("Spring");
        al.add("Hibernate");
        al.add("JDBC");
        al.add("Servlet");
        // System.out.println(al);

        for (int i = 0; i < al.size(); i++) {
            System.out.println("The String is : " + al.get(i));
        }

        ArrayList newlist = new ArrayList<>();
        newlist.add(1);
        newlist.add(10);
        newlist.add(100);
        newlist.add(1000);
        newlist.add(10000);
        al.addAll(newlist);
        // System.out.println(al.contains(10));
    }
}

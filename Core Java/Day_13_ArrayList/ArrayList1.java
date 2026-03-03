package Day_13_ArrayList;

import java.util.*;

public class ArrayList1 {
    public static void main(String[] args) {
        ArrayList<Object> a = new ArrayList<>();
        System.out.println("------- Adding --------------");
        a.add(10);
        a.add(20);
        a.add(30);
        a.add("Hi");
        a.add("Bye");
        a.add("swaha");
        a.add(1210);
        a.add(100);
        a.add(2.2121);
        a.add("Pora P**Ka");
        System.out.println(a + "\n\n");

        System.out.println("------- Remove --------------");
        System.out.println("Removing: " + a.remove(5));
        System.out.println(a + "\n\n");

        System.out.println("------- Contain --------------");
        System.out.println("Contain: " + a.contains("Bye"));
        System.out.println(a + "\n\n");

        System.out.println("------- Size() --------------");
        System.out.println("size : " + a.size());
        System.out.println(a + "\n\n");

        System.out.println("------- set --------------");
        System.out.println("Set: " + a.set(0, "Bye"));
        System.out.println(a + "\n\n");

        System.out.println("------- Get --------------");
        System.out.println("get: " + a.get(8));
        System.out.println(a + "\n\n");

        System.out.println("------- isEmpty --------------");
        System.out.println("isEmpty(): " + a.isEmpty());
        System.out.println(a + "\n\n");

        System.out.println("------- getFirst/getLast --------------");
        System.out.println("getFirst(): " + a.getFirst());
        System.out.println("getLast(): " + a.getLast());
        System.out.println(a + "\n\n");

        System.out.println("------- IndexOf --------------");
        System.out.println("IndexOf(): " + a.indexOf("Hi"));
        System.out.println(a + "\n\n");

        System.out.println("------- Clear --------------");
        a.clear();
        System.out.println(a + "\n\n");

        System.out.println("------- Constructors --------------");
        ArrayList<Object> a1 = new ArrayList<>(2);
        System.out.println("Initial capacity 2: " + a1 + "\n\n");

        ArrayList<Object> a2 = new ArrayList<>(a);
        System.out.println("Copy constructor: " + a2 + "\n\n");

        System.out.println("------- addAll --------------");
        a1.addAll(a2);
        System.out.println("addAll result: " + a1 + "\n\n");

        System.out.println("------- removeAll --------------");
        a1.removeAll(a2);
        System.out.println("removeAll result: " + a1 + "\n\n");

        System.out.println("------- retainAll --------------");
        a1.add("Test");
        a1.retainAll(a2);
        System.out.println("retainAll result: " + a1 + "\n\n");

        System.out.println("------- toArray --------------");
        Object[] arr = a2.toArray();
        System.out.println("toArray: " + Arrays.toString(arr) + "\n\n");

        System.out.println("------- ensureCapacity --------------");
        a1.ensureCapacity(20);
        System.out.println("ensureCapacity done\n\n");

        System.out.println("------- trimToSize --------------");
        a1.trimToSize();
        System.out.println("trimToSize done");
    }
}
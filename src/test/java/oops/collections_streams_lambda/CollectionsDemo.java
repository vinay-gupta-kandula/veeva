package oops.collections_streams_lambda;
import java.util.*;

public class CollectionsDemo {

    public static void main(String[] args) {

        System.out.println("===== ARRAYLIST =====");

        ArrayList<String> names = new ArrayList<>();

        names.add("Vinay");
        names.add("Rahul");
        names.add("Kiran");
        names.add("Vinay");

        System.out.println(names);
        System.out.println("First Element: " + names.get(0));

        names.set(1, "Arjun");
        names.remove("Kiran");

        System.out.println("After Update: " + names);
        System.out.println("Size: " + names.size());

        System.out.println("\n===== LINKEDLIST =====");

        LinkedList<Integer> numbers = new LinkedList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        numbers.addFirst(5);
        numbers.addLast(40);

        System.out.println(numbers);

        numbers.removeFirst();
        numbers.removeLast();

        System.out.println("After Removal: " + numbers);

        System.out.println("\n===== HASHSET =====");

        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10);

        System.out.println(set);
        System.out.println("Contains 20: " + set.contains(20));

        System.out.println("\n===== LINKEDHASHSET =====");

        LinkedHashSet<String> linkedSet = new LinkedHashSet<>();

        linkedSet.add("Java");
        linkedSet.add("Python");
        linkedSet.add("Selenium");
        linkedSet.add("Java");

        System.out.println(linkedSet);

        System.out.println("\n===== TREESET =====");

        TreeSet<Integer> treeSet = new TreeSet<>();

        treeSet.add(50);
        treeSet.add(10);
        treeSet.add(30);
        treeSet.add(20);

        System.out.println(treeSet);

        System.out.println("\n===== HASHMAP =====");

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Vinay");
        students.put(102, "Rahul");
        students.put(103, "Kiran");

        System.out.println(students);
        System.out.println("Student 101: " + students.get(101));

        students.put(102, "Arjun");

        System.out.println("After Update: " + students);

        students.remove(103);

        System.out.println("After Removal: " + students);

        System.out.println("\n===== LINKEDHASHMAP =====");

        LinkedHashMap<Integer, String> linkedMap = new LinkedHashMap<>();

        linkedMap.put(1, "Java");
        linkedMap.put(2, "Python");
        linkedMap.put(3, "Selenium");

        System.out.println(linkedMap);

        System.out.println("\n===== QUEUE =====");

        Queue<Integer> queue = new LinkedList<>();

        queue.add(100);
        queue.add(200);
        queue.add(300);

        System.out.println(queue);

        System.out.println("Removed: " + queue.poll());

        System.out.println("After Removal: " + queue);

        System.out.println("\n===== PRIORITY QUEUE =====");

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();

        priorityQueue.add(40);
        priorityQueue.add(10);
        priorityQueue.add(30);
        priorityQueue.add(20);

        System.out.println("Smallest Element: " + priorityQueue.peek());

        while (!priorityQueue.isEmpty()) {
            System.out.println(priorityQueue.poll());
        }
    }
}

import java.util.*;

class Person {
    String firstName;
    String lastName;
    int age;

    public Person(String f, String l, int a) {
        this.firstName = f;
        this.lastName = l;
        this.age = a;
    }

    public void print() { // Printing details of the person
        System.out.println("Person name: " + lastName + ", " + firstName + " | Age: " + age);
    }
}

// Using comparators to reuse the same sorting function

class sortName implements Comparator<Person> {
    // Using string.compareTo() to compare strings
    public int compare(Person p1, Person p2) {
        return p2.lastName.compareTo(p1.lastName);
    }
}

class sortAge implements Comparator<Person> {
    // Using integer.compare to compare numbers
    public int compare(Person p1, Person p2) {
        return Integer.compare(p2.age, p1.age);
    }
}

class Queue {
    ArrayList<Person> queue = new ArrayList<>();

    public void add(Person p) { // Adding to queue
        queue.add(p);
    }

    public void remove(Person p) { // Checking if queue isn't empty then removing first person
        if (!queue.isEmpty()) {
            queue.removeFirst();
        }
    }

    public void print() { // Printing contents of the queue
        for (Person p: queue) {
            p.print();
        }
    }

    public void promptAdd() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Adding new person to queue");
        System.out.println("Enter first name: ");
        String fName = sc.nextLine();
        System.out.println("Enter last name: ");
        String lName = sc.nextLine();
        System.out.println("Enter age: ");
        int age = sc.nextInt();
        this.add(new Person(fName, lName, age));
    }

    public void nameSort() { // Convenient sorting method
        quickSort(queue, new sortName(), 0, this.queue.size() - 1);
    }

    public void ageSort() { // Convenient sorting method
        quickSort(queue, new sortAge(), 0, this.queue.size() - 1);
    }

    private static <Person> void quickSort(ArrayList<Person> list, Comparator<Person> comp, int low, int high) {
        if (low < high) {
            int pIndex = partition(list, comp, low, high);
            // Recursively sorting each side
            quickSort(list, comp, low, pIndex - 1);
            quickSort(list, comp, pIndex + 1, high);
        }
    }

    private static <Person> int partition(ArrayList<Person> list, Comparator<Person> comp, int low, int high) {
        int i = low - 1;
        for (int j = low; j < high; j++) {
            // Using comparator to be able to sort strings as well as ints
            if (comp.compare(list.get(j), list.get(high)) <= 0) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list,i + 1, high);
        return i + 1;
    }
}

public class Main {

    public static void main(String[] args) {
        // Creating new queue & populating
        Queue people = new Queue();
        for (int i = 1; i <= 5; i++) {
            people.promptAdd();
        }

        System.out.println("Unsorted Queue\n-------------------");
        people.print();

        people.nameSort();
        System.out.println("\nQueue sorted by name\n-------------------");
        people.print();

        people.ageSort();
        System.out.println("\nQueue sorted by age\n-------------------");
        people.print();

    }
}
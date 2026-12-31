import java.util.ArrayList;
import java.util.Objects;

// This represents a generic bag data structure that will allow
// duplicate elements and does not require a specific order
public class Bag<T> {

    // This will store the elements within the bag
    private ArrayList<T> items;

    // Constructor that initializes an empty bag
    public Bag() {
        items = new ArrayList<>();
    }

    // This will add an element to the bag and allows duplicates
    public void add(T item) {
        items.add(item);
    }

    // This will remove one occurrence of an element if it exists
    public void remove(T item) {
        items.remove(item);
    }

    // This will check whether an element exists within the bag
    public boolean contains(T item) {
        return items.contains(item);
    }

    // This will count the number of occurrences of an element
    public int count(T item) {
        int total = 0;

        for (T element : items) {
            if (Objects.equals(element, item)) {
                total++;
            }
        }

        return total;
    }

    // This will return the total number of elements including duplicates
    public int size() {
        return items.size();
    }

    // This will merge all elements from another bag into the current bag
    public void merge(Bag<T> otherBag) {
        items.addAll(otherBag.items);
    }

    // This will create a new bag containing only distinct elements
    public Bag<T> distinct() {
        Bag<T> distinctBag = new Bag<>();

        for (T element : items) {
            if (!distinctBag.contains(element)) {
                distinctBag.add(element);
            }
        }

        return distinctBag;
    }

    // This will display the current contents of the bag
    public void printBag() {
        System.out.println(items);
    }
}
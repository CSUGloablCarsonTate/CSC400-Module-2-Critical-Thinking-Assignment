public class BagTest2 {

    public static void main(String[] args) {

        // Creates two Bag instances that store String elements
        Bag<String> fruitBag1 = new Bag<>();
        Bag<String> fruitBag2 = new Bag<>();

        // This will add elements to the first bag including duplicates
        fruitBag1.add("Apple");
        fruitBag1.add("Banana");
        fruitBag1.add("Orange");
        fruitBag1.add("Grape");
        fruitBag1.add("Apple");
        fruitBag1.add("Banana");
        fruitBag1.add("Orange");
        fruitBag1.add("Banana");
        fruitBag1.add("Apple");
        fruitBag1.add("Grape");
        fruitBag1.add("Banana");
        fruitBag1.add("Orange");
        fruitBag1.add("Apple");
        fruitBag1.add("Banana");

        // This will add elements to the second bag including duplicates
        fruitBag2.add("Mango");
        fruitBag2.add("Banana");
        fruitBag2.add("Apple");
        fruitBag2.add("Mango");
        fruitBag2.add("Orange");
        fruitBag2.add("Banana");
        fruitBag2.add("Mango");
        fruitBag2.add("Apple");
        fruitBag2.add("Banana");
        fruitBag2.add("Mango");

        // This will display the original contents of both bags
        System.out.println("Original Bag 1 Contents:");
        fruitBag1.printBag();

        System.out.println("\nOriginal Bag 2 Contents:");
        fruitBag2.printBag();

        // This will display the total number of elements in each bag
        System.out.println("\nTesting the Size Method:");
        System.out.println("Bag 1 Size: " + fruitBag1.size());
        System.out.println("Bag 2 Size: " + fruitBag2.size());

        // This will merge the elements from Bag 2 into Bag 1
        System.out.println("\nMerging Bag 2 into Bag 1.");
        fruitBag1.merge(fruitBag2);

        // This displays the merged bag contents and size
        System.out.println("\nMerged Bag Contents:");
        fruitBag1.printBag();
        System.out.println("Merged Bag Size: " + fruitBag1.size());

        // This will count the occurrences of each fruit after merging
        System.out.println("\nTesting the Count Method After Merging:");
        System.out.println("Apple Count: " + fruitBag1.count("Apple"));
        System.out.println("Banana Count: " + fruitBag1.count("Banana"));
        System.out.println("Orange Count: " + fruitBag1.count("Orange"));
        System.out.println("Grape Count: " + fruitBag1.count("Grape"));
        System.out.println("Mango Count: " + fruitBag1.count("Mango"));

        // This will create a new bag containing only distinct elements
        System.out.println("\nCreating a New Bag Containing Distinct Elements.");
        Bag<String> distinctBag = fruitBag1.distinct();

        // This will display the distinct bag contents and size
        System.out.println("\nDistinct Bag Contents:");
        distinctBag.printBag();
        System.out.println("Distinct Bag Size: " + distinctBag.size());

        // This will verify that the merged bag remains unchanged
        System.out.println("\nMerged Bag Contents After Distinct Method:");
        fruitBag1.printBag();
        System.out.println("Merged Bag Size: " + fruitBag1.size());

        // This will verify that the second bag remains unchanged
        System.out.println("\nBag 2 Contents After Merge:");
        fruitBag2.printBag();
        System.out.println("Bag 2 Size: " + fruitBag2.size());
    }
}
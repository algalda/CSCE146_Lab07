//Written by Robert Albetel
import java.io.*;
import java.util.*;
public class FruitTreeTester {
    public static final String DELIM = "\t";
    public static final String FILE_NAME = "fruitFile.txt";
    public static void main(String[] args) {
        LinkedBST<Fruit> fruitTree = readFile(FILE_NAME);
        System.out.println("Preorder Traversal:");
        fruitTree.printPreorder();
        System.out.println("Inorder Traversal:");
        fruitTree.printInorder();
        System.out.println("Postorder Traversal:");
        fruitTree.printPostorder();
        Fruit target = new Fruit("apple", 0.4859853412170728);
        System.out.println("deleting " + target.toString());
        fruitTree.remove(target);
        System.out.println("Inorder Traversal After Deletion:");
        fruitTree.printInorder();
    }
    public static LinkedBST<Fruit> readFile(String filename) {
        LinkedBST<Fruit> tree = new LinkedBST<>();
        try {
            Scanner fileScanner = new Scanner(new File(filename));
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                if (line.contains(DELIM) == false) {
                    continue; // skip lines without the delimiter
                }
                String[] parts = line.split(DELIM);
                String type = parts[0];
                double weight = Double.parseDouble(parts[1]);
                Fruit fruit = new Fruit(type, weight);
                tree.add(fruit);
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        }
        return tree;
    }
}

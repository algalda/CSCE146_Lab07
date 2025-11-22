
//Robert Albetel
public class LinkedBST<T extends Fruit>
{
    private class Node
    {
        T data;
        Node leftChild;
        Node rightChild;
        public Node(T item)
        {
            data = item;
            leftChild = rightChild = null;
        }
    }

    private Node root; // head

    public LinkedBST()
    {
        root = null;
    }

    public void add(T item)
    {
        if(root == null)
            root = new Node(item);
        else
            add(root, item);
    }

    private Node add(Node current, T item)
    {
        if(current == null)
            current = new Node(item);
        else if(item.getWeight() < current.data.getWeight()) // GO LEFT
            current.leftChild = add(current.leftChild, item);
        else if(item.getWeight() > current.data.getWeight()) // GO RIGHT
            current.rightChild = add(current.rightChild, item);
        return current;
    }

    public void printPreorder()
    {
        printPreorder(root);
    }

    private void printPreorder(Node current)
    {
        if(current == null)
            return;
        System.out.println(current.data); // PROCESS
        printPreorder(current.leftChild); // LEFT
        printPreorder(current.rightChild); // RIGHT
    }

    public void printInorder()
    {
        printInorder(root);
    }

    private void printInorder(Node current)
    {
        if(current == null)
            return;
        printInorder(current.leftChild); // LEFT
        System.out.println(current.data); // PROCESS
        printInorder(current.rightChild); // RIGHT
    }

    public void printPostorder()
    {
        printPostorder(root);
    }

    private void printPostorder(Node current)
    {
        if(current == null)
            return;
        printPostorder(current.leftChild); // LEFT
        printPostorder(current.rightChild); // RIGHT
        System.out.println(current.data); // PROCESS
    }

    public void remove(T item)
    {
        root = remove(root, item);
    }

    private Node remove(Node current, T item)
    {
        // Find the node
        if(current == null)
            return null;
        else if(item.getWeight() < current.data.getWeight())
            current.leftChild = remove(current.leftChild, item);
        else if(item.getWeight() > current.data.getWeight())
            current.rightChild = remove(current.rightChild, item);
        else // FOUND IT!
        {
            if(current.rightChild == null)
                return current.leftChild;
            else if(current.leftChild == null)
                return current.rightChild;
            Node temp = findMinInTree(current.rightChild);
            current.data = temp.data;
            current.rightChild = remove(current.rightChild, temp.data);
        }
        return current;
    }

    private Node findMinInTree(Node current)
    {
        if(current == null)
            return null;
        else if(current.leftChild == null)
            return current;
        else
            return findMinInTree(current.leftChild);
    }
}

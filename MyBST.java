import java.util.ArrayList;

//Source for implementing generic type BSTNode constructor and fixing related errors
//https://stackoverflow.com/questions/19128858/implementing-node-as-a-generic-class

// This is the inner class that defines the node structure for the binary search tree
class BSTNode<R> {
    R record;
    BSTNode<R> left;
    BSTNode<R> right;

    public BSTNode(R record) {
        this.record = record;
        this.left = null;
        this.right = null;
    }

}

public class MyBST {
    private BSTNode <PeopleRecord> root;
    private int size;

    // Constructor
    public MyBST() {
        this.root = null;
        this.size = 0;
    }

    public BSTNode<PeopleRecord> get_root() {
        return root;
    }

    // helper recursive method to count nodes
    private int countNodes(BSTNode<PeopleRecord> node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodes(node.left) + countNodes(node.right);
    }
    // helper recursive method to get height
    private int getHeight(BSTNode<PeopleRecord> node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = getHeight(node.left);
        int rightHeight = getHeight(node.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    //returns the total number of nodes and the height of the tree
    public int[] getInfo() {
        int[] result = new int[2];
        result[0] = countNodes(root);
        result[1] = getHeight(root);
        return result;
    }


    // helper method for recursive insert (using PeopleRecord's compareTo method)
    private BSTNode insertRec(BSTNode<PeopleRecord> root, PeopleRecord record) {
        // Base case: if tree is empty, create new node
        if (root == null) {
            return new BSTNode(record);
        }

        // Use PeopleRecord's compareTo method for comparison
        int comparison = record.compareTo(root.record);

        if (comparison < 0) {
            // New record is smaller - go left
            root.left = insertRec(root.left, record);
        } else if (comparison > 0) {
            // New record is larger - go right
            root.right = insertRec(root.right, record);
        } else {
            // Records are equal (same names) - handle duplicates
            // You could choose to not insert, or insert to the right
            // For this implementation, we'll insert to the right
            root.right = insertRec(root.right, record);
        }

        return root;
    }

    // Adds a node into the tree
    public void insert(PeopleRecord record) {
        root = insertRec(root, record);
        size++;
    }

    // helper method for recursive search
    private void searchRec(BSTNode<PeopleRecord> node, String firstName, String familyName,
                           ArrayList<PeopleRecord> results) {
        if (node == null) {
            return;
        }

        // Check if current node matches using PeopleRecord's getters
        if (node.record.get_given_name().equalsIgnoreCase(firstName) &&
                node.record.get_family_name().equalsIgnoreCase(familyName)) {
            results.add(node.record);
        }

        // Search both subtrees (since names could be in either due to duplicates)
        searchRec(node.left, firstName, familyName, results);
        searchRec(node.right, firstName, familyName, results);
    }




    // Search: Takes first/given name and family name as parameters, returns all matching records
    public ArrayList<PeopleRecord> search(String firstName, String familyName) {
        ArrayList<PeopleRecord> results = new ArrayList<>();
        searchRec(root, firstName, familyName, results);
        return results;
    }




    // ADDITIONAL CODE inorder traversal for testing
    public void inorderTraversal() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(BSTNode<PeopleRecord> node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.println(node.record.get_given_name() + " " +
                    node.record.get_family_name());
            inorderRec(node.right);
        }
    }

    
//ADDITION FEATURE: METHOD TO VISUALIZE BST NODES STRUCTURES
    public void printBST() { //first method to be called for the root node (when method is called without any parameters)
        printBST(root, 0,"");
    }


    private void printBST(BSTNode<PeopleRecord> node,int level, String side) { //recursive printing method to be called for any subsequent myBST nodes after the root node
        if(node==null) return;
        for(int i =0; i<level;i++){
            System.out.print(" ");
        }
        System.out.println("|--"+side+ node.record.get_given_name());

        printBST(node.left, level+1,"left child ");
        printBST(node.right, level+1, "right child ");

    }
}

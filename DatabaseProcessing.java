import java.io.File;                  // Import the File class
import java.io.FileNotFoundException; // Import this class to handle errors
import java.util.Scanner;             // Import the Scanner class to read text files
import java.util.Arrays;
import java.util.ArrayList;
		


class DatabaseProcessing{

	//Pseudocode:
	//1. load the file, extract each line from it
	//2. use each string line to create a PeopleRecord object
	//3. add each PeopleRecord object to the BST tree
	//4. get info
	public static MyBST loadData(String file){
		File fileObj = new File(file); 
		MyBST node = new MyBST(); //initialize Binary Search Tree obj
		try (Scanner sc = new Scanner(fileObj)) { //try with resources, Scanner will be closed automatically
		      //for each line, create a PeopleRecord object, insert it to BST
		      while (sc.hasNextLine()) {
		        String txt_line = sc.nextLine();
		        PeopleRecord newPerson = new PeopleRecord(txt_line);
		        node.insert(newPerson);
		      }
		} catch (FileNotFoundException e) { //catch exceptions occured by file processing
		      System.out.println("An error occurred.");
		      e.printStackTrace();
		    }
		//System.out.println(Arrays.toString(node.getInfo())); //info of BST 
		//node.inorderTraversal();
		return node;   

	}

	public static void sort(MyBST tree){
		//use traversal to iterate through tree nodes
		// each time, insert an object to heap
		//add heap sort method in MyHeap class

		MyHeap heapObj = new MyHeap();
		inorderHeap(tree.get_root(),heapObj);
		ArrayList<PeopleRecord> heap_list = heapObj.get_heap_array(); //linked list for heap tree
		//System.out.println(Arrays.toString(heap));
		
		//heap sort for max heap
		int n = heap_list.size();
		for (int i = n - 1; i > 0; i--) {
            // Move current root to end
            PeopleRecord temp = heap_list.get(0);
            heap_list.set(0,heap_list.get(i));
            heap_list.set(i,temp);

            // Call max heapify on the reduced heap
            heapObj.heapifydown(0, i);
        }
        buildTree(heap_list);
			
        //test out results
        for (PeopleRecord person : heap_list) {
        System.out.println(
            person.get_given_name() + " " +
            person.get_family_name()
        );
    }
	}
	//inorder traversal -->to heapify BST tree
	private static void inorderHeap(BSTNode node, MyHeap heaplst) {
        if (node != null) {
            inorderHeap(node.left, heaplst);
            heaplst.insert(node.record);
            inorderHeap(node.right, heaplst);
        }
    }

    //build a tree linked list using an arraylist
    private static BSTNode buildTree(ArrayList<PeopleRecord> list) {
        if (list.isEmpty()) return null;
        BSTNode root = new BSTNode(list.get(0));
        ArrayList<BSTNode> q = new ArrayList<>();
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < list.size()) {
            BSTNode node = q.get(0);
            q.remove(0);
            if (i < list.size()) {
                node.left = new BSTNode(list.get(i));
                q.add(node.left);
            }
            i++;
            if (i < list.size()) {
                node.right = new BSTNode(list.get(i));
                q.add(node.right);
            }
            i++;
        }
        return root;
    }

	public static void main(String[] args){
		//loadData("people.txt");
		sort(loadData("people.txt"));
	}
}
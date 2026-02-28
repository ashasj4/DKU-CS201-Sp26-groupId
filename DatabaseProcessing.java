//Resources:
// Java Read Files: https://www.w3schools.com/java/java_files_read.asp
// Heap Sort Inspiration: https://www.geeksforgeeks.org/dsa/heap-sort/
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Comparator;
import java.io.File;
import java.util.Scanner;             
import java.util.Arrays;



public class DatabaseProcessing {
    private MyBST bst; //creating an instance variable to be used when acessing myBST methods

    private MyHashMap<String,Integer> myHashMap; //instance variable to be used when acessing myHashmap methods
    private String srcFile = "people.txt";



    /*
SEARCH FUNCTION: Takes a person’s first/given name and family name as parameters, uses
the method search in the class MyBST and returns all records that match the
names* */
    private ArrayList<PeopleRecord> search(String firstName, String familyName){
        ArrayList<PeopleRecord> matches = bst.search(firstName, familyName);
        return matches;
    }
/*
GETMOSTFREQUENTWORDS FUNCTION: Takes an integer count and len as parameters. It
returns the top count most frequently appearing words (whose length is no less
than the len) in the file "people.txt" and the frequency of each word.

The "word" here only includes those from the fields "given name; family
name; company name; address; city; county; state" and it must
not contain anything but 26 alphabets;

If the parameter len is smaller than 3, the method prints an error message
and throws a customized exception "ShortLengthException"

* */

    public  ArrayList<MyHashMap<String,Integer>.Entry<String,Integer>> getMostFrequentWords(int count, int len) throws ShortLengthException{
        //CUSTOM EXCEPTION CHECK - if the length is less than 3 the custom exception ShortLengthException and it's message will run for the user
        if (len < 3) {
            System.out.println("Error: length must be at least 3.");
            throw new ShortLengthException("Length cannot be smaller than 3.");
        }
        MyHashMap<String,Integer> WordFrequencyMap = new MyHashMap<>(10007);

        //File reading into HashMap key-value pairs (word = key, value = frequency)
        try (BufferedReader br = new BufferedReader(new FileReader(srcFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = new String[6];
                words = line.split(";"); //first split all the different attributes/fields
                for(int i = 0; i<6;i++){ //iterating through all the diff string attributes
                    String currentword[] = words[i].split(" "); //for fields such as adress or last name ->that have strings with multiple words in it
                    for(int j =0; j< currentword.length;j++){ //iterating through each word in each attribute
                        String word = currentword[j];
                        word = word.replaceAll("[^a-zA-Z]", "").toLowerCase(); //making all words lowercase so
                        if(word.length()>=len){
                            if(WordFrequencyMap.search(word)) {
                                int currentCount = WordFrequencyMap.get(word);
                                WordFrequencyMap.put(word, currentCount+1);
                            }
                            else{
                                WordFrequencyMap.put(word,1);
                            }
                        }

                    }
                }

            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        @SuppressWarnings("unchecked")
        ArrayList<MyHashMap<String,Integer>.Entry<String, Integer>> entries = WordFrequencyMap.getAllEntries();

        Comparator<MyHashMap<String,Integer>.Entry<String, Integer>> wordFreqComparator = (s1,s2) ->s2.value.compareTo(s1.value);
        //SAME AS: if (s1.value > s2.value) {return -1; } elseif(s1.value=s2.value){return 0} else {return -`1 }
        //comparator argument (lambda) logic = return negative if obj2 should come before obj1
        entries.sort(wordFreqComparator);
        int range = Math.min(count, entries.size());
        ArrayList<MyHashMap<String,Integer>.Entry<String, Integer>> topWordResult = new ArrayList<>();

        for(int i=0;i<range;i++){
            topWordResult.add(entries.get(i));
        }
        return topWordResult;
    }

    //Pseudocode:
    //1. load the file, extract each line from it
    //2. use each string line to create a PeopleRecord object
    //3. add each PeopleRecord object to the BST tree
    //4. get info
    //For this method, I got help from w3schools with file reading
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
    //heapsort method. Since our heap is min, heap sort method will sort data in a descending way according to alphabetical order.
    public static void sort(MyBST tree){
        //use traversal to iterate through tree nodes
        // each time, insert an object to heap
        //add heap sort method in MyHeap class

        MyHeap<PeopleRecord> heapObj = new MyHeap<>();
        inorderHeap((BSTNode<PeopleRecord>)tree.get_root(),heapObj);
        ArrayList<PeopleRecord> heap_list = heapObj.get_heap_array(); //linked list for heap tree
        //System.out.println(Arrays.toString(heap));

        //heap sort for max heap, inspired by Geeksforgeeks
        int n = heap_list.size();
        for (int i = n - 1; i > 0; i--) {
            // Move current root to end
            PeopleRecord temp = heap_list.get(0);
            heap_list.set(0,heap_list.get(i));
            heap_list.set(i,temp);

            // Call max heapify on the reduced heap
            heapObj.heapifydown(0, i);
        }
        //ADDITIONAL way to store tree--> linked list
        BSTNode<PeopleRecord> newRoot = buildTree(heap_list);
    
            
        //test out results
        printHeapPretty(heap_list); //using visualization
        /*
        for (PeopleRecord person : heap_list) {
        System.out.println(
            person.get_given_name() + " " +
            person.get_family_name()
        );
        }
        */
        
    }
    //inorder traversal -->to heapify BST tree
    private static void inorderHeap(BSTNode <PeopleRecord> node, MyHeap<PeopleRecord> heaplst) {

        if (node != null) {
            inorderHeap(node.left, heaplst);
            heaplst.insert(node.record);
            inorderHeap(node.right, heaplst);
        }
    }

    //build a tree linked list using an arraylist
    private static BSTNode<PeopleRecord> buildTree(ArrayList<PeopleRecord> list) {
        if (list.isEmpty()) return null;
        BSTNode<PeopleRecord> root = new BSTNode<>(list.get(0));
        ArrayList<BSTNode<PeopleRecord>> q = new ArrayList<>();
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < list.size()) {
            BSTNode<PeopleRecord> node = q.get(0);
            q.remove(0);
            if (i < list.size()) {
                node.left = new BSTNode<>(list.get(i));
                q.add(node.left);
            }
            i++;
            if (i < list.size()) {
                node.right = new BSTNode<>(list.get(i));
                q.add(node.right);
            }
            i++;
        }
        return root;
    }

    //VISUALIZATION
    // Prints the heap in a tree-like format (level by level)
    public static void printHeapPretty(ArrayList<PeopleRecord> heap) {
        int n = heap.size();   // total number of elements in heap
        int level = 0;         // current level in the heap
        int index = 0;         // index to track position in array

        // Continue until all elements are printed
        while (index < n) {

            // Number of nodes at current level (1, 2, 4, 8, ...)
            int nodesInLevel = (int) Math.pow(2, level);
            
            // Calculate indentation to make output look like a tree
            int spaces = (int) Math.pow(2, 4 - level);
            printSpaces(spaces);

            // Print all nodes in this level
            for (int i = 0; i < nodesInLevel && index < n; i++) {
                System.out.print("[" + heap.get(index).get_given_name() + "]");
                printSpaces(spaces * 2);  // spacing between nodes
                index++;
            }

            System.out.println();  // move to next line
            level++;               // go to next level
        }
    }
    //helper method to printHeapPretty method, printing spaces
    private static void printSpaces(int count) {
    for (int i = 0; i < count; i++) {
        System.out.print(" ");
    }
    }



    //Testing and Printing Out Results
    public static void main(String[] arg) throws ShortLengthException{
        System.out.println("-----------------------------------");
        System.out.println("This is the testing and output for loadData() method, BST inorder traversal: ");
        System.out.println("-----------------------------------");
        MyBST tree = loadData("people.txt");
        tree.inorderTraversal();
        System.out.println("-----------------------------------");
        System.out.println("-----------------------------------");
        System.out.println("");
        System.out.println("");
        System.out.println("This is the testing and output for sort() method, Heap inorder traversal: ");
        System.out.println("-----------------------------------");
        sort(tree);
        System.out.println("-----------------------------------");
        System.out.println("-----------------------------------");
        System.out.println("");
        System.out.println("");
    //TEST FOR GETMOSTFREQUENTWORD
        System.out.println("---------------------------------------------------------------");
        System.out.println("This is the testing and output for getMostFrequentWords()");
        System.out.println("---------------------------------------------------------------");
        DatabaseProcessing db = new DatabaseProcessing();
        //testing the shortlengthexception 
         try {
            System.out.println("Testing ShortLengthException...");
            db.getMostFrequentWords(5, 2);  // len < 3 → should trigger exception
        } catch (ShortLengthException e) {
            System.out.println("Caught ShortLengthException successfully!");
            System.out.println("Message: " + e.getMessage());
        }
    
        //testing the normal (in-bounds) use of the method
        ArrayList<MyHashMap<String, Integer>.Entry<String, Integer>> topWords =
                db.getMostFrequentWords(10, 3);
    
        System.out.println("Top " + 10 + " most frequent words:");
        for (MyHashMap<String, Integer>.Entry<String, Integer> entry : topWords) {
            System.out.println(entry.key + " : " + entry.value);
        }
        System.out.println("-------------------End Testing for getMostFrequentWords()-------------------- ");
        System.out.println("-----------------------------------------------------------------------------");

        
        System.out.println("---------------------------------------------------------------");
        System.out.println("This is the testing of the Additional Method for the MyBST node visualization");
        System.out.println("---------------------------------------------------------------");
        
        MyBST testBST = new MyBST();//new instance for this test

        // adding sample people records
        PeopleRecord p1 = new PeopleRecord("John;Doe;Company1;123 Main St;New York;NY;NY;10001;123-4567;123-4568;john@email.com;web1.com;01/01/1990");
        PeopleRecord p2 = new PeopleRecord("Alice;Smith;Company2;456 Oak Ave;Los Angeles;LA;CA;90001;234-5678;234-5679;alice@email.com;web2.com;02/02/1991");
        PeopleRecord p3 = new PeopleRecord("Bob;Johnson;Company3;789 Pine Rd;Chicago;Cook;IL;60601;345-6789;345-6780;bob@email.com;web3.com;03/03/1992");
        PeopleRecord p4 = new PeopleRecord("Zoe;Williams;Company4;321 Elm St;Houston;Harris;TX;77001;456-7890;456-7891;zoe@email.com;web4.com;04/04/1993");
        PeopleRecord p5 = new PeopleRecord("Charlie;Brown;Company5;654 Cedar Ln;Phoenix;Maricopa;AZ;85001;567-8901;567-8902;charlie@email.com;web5.com;05/05/1994");


        testBST.insert(p1); // John
        testBST.insert(p2); // Alice
        testBST.insert(p3); // Bob
        testBST.insert(p4); // Zoe
        testBST.insert(p5); // Charlie

        //printing out the tree visualization
        System.out.println("BST STRUCTURE:");
        testBST.printBST();

        // Print the tree info
        int[] info = testBST.getInfo();
        System.out.println("\nTree Statistics:");
        System.out.println("  Total nodes: " + info[0]);
        System.out.println("  Tree height: " + info[1]);

        System.out.println("--------------------------------------------------------------------------------- ");
        System.out.println("----------------------------------------------------------------------------------");

        
             
}
}






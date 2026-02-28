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

Comparator understanding and implementation [line 90-92]: https://edstem.org/us/courses/89290/discussion/7610510 (my previous post in ed discussion)
https://www.geeksforgeeks.org/java/java-comparator-interface/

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

        //TEST FOR SEARCH
        System.out.println("---------------------------------------------------------------");
        System.out.println("This is the testing and output for search()");
        System.out.println("---------------------------------------------------------------");
        DatabaseProcessing db = new DatabaseProcessing();
        db.bst = new MyBST();
        //inserting random testcases copied from person.txt
        db.bst.insert(new PeopleRecord("Danica;Bruschke;Stevens, Charles T;840 15th Ave;Waco;McLennan;TX;76708;254-782-8569;254-205-1422;danica_bruschke@gmail.com;http://www.stevenscharlest.com;03/20/1975"));
        db.bst.insert(new PeopleRecord("Chanel;Caudy;Professional Image Inc;86 Nw 66th St #8673;Shawnee;Johnson;KS;66218;913-388-2079;913-899-1103;chanel.caudy@caudy.org;http://www.professionalimageinc.com;09/13/1980"));
        db.bst.insert(new PeopleRecord("Josephine;Darakjy;Chanay, Jeffrey A Esq;4 B Blue Ridge Blvd;Brighton;Livingston;MI;48116;810-292-9388;810-374-9840;josephine_darakjy@darakjy.org;http://www.chanayjeffreyaesq.com;01/12/1976"));
        db.bst.insert(new PeopleRecord("Marcia;France;Rousseaux, Michael Esq;56 E Morehead St;Laredo;Webb;TX;78045;956-537-6195;956-841-7216;calbares@gmail.com;http://www.rousseauxmichaelesq.com;11/04/1983"));

        System.out.println("Searching for Chanel Caudy (person who's record has been added in)");
        ArrayList<PeopleRecord> results = db.search("Chanel","Caudy");
        if(!results.isEmpty()){
            System.out.println("Found " + results.size() + " record(s):");
            for (PeopleRecord record : results) { //for loop since the return type for search is an ArrayList
                System.out.println("  - " + record.get_given_name() + " " + record.get_family_name());
        }
        }else{
            System.out.println("Not found");
        }

        System.out.println("");

        System.out.println("Searching for Mustafa Misir (person who's record has NOT been added in)");
        results = db.search("Mustafa","Misir");
        if(!results.isEmpty()){
            System.out.println("Found " + results.size() + " record(s):");
            for (PeopleRecord record : results) {
                System.out.println("  - " + record.get_given_name() + " " + record.get_family_name());
            }
        }else{
            System.out.println("This person is not found in the records");
        }
        System.out.println("");
        System.out.println("-------------------End Testing for search()---------------------------------- ");
        System.out.println("-----------------------------------------------------------------------------");
        System.out.println("");
        System.out.println("");



        //TEST FOR GETMOSTFREQUENTWORD
        System.out.println("---------------------------------------------------------------");
        System.out.println("This is the testing and output for getMostFrequentWords()");
        System.out.println("---------------------------------------------------------------");

        //testing the shortlengthexception
        try {
            System.out.println("Testing ShortLengthException...");
            System.out.println("");
            db.getMostFrequentWords(5, 2);  // len < 3 → should trigger ShortLengthException
        } catch (ShortLengthException e) {
            System.out.println("Caught ShortLengthException successfully!");
            System.out.println("Message: " + e.getMessage());
        }
        System.out.println("");
        System.out.println("");

        //testing the normal (in-bounds) use of the method
        ArrayList<MyHashMap<String, Integer>.Entry<String, Integer>> topWords =
                db.getMostFrequentWords(10, 3);

        System.out.println("Top " + 10 + " most frequent words:");
        for (MyHashMap<String, Integer>.Entry<String, Integer> entry : topWords) {
            System.out.println(entry.key + " : " + entry.value);
        }
        System.out.println("-------------------End Testing for getMostFrequentWords()-------------------- ");
        System.out.println("-----------------------------------------------------------------------------");
        System.out.println("");
        System.out.println("");



        System.out.println("---------------------------------------------------------------");
        System.out.println("This is the testing of the Additional Method for the MyBST node visualization");
        System.out.println("---------------------------------------------------------------");

        MyBST testBST = new MyBST();

        // adding sample people records

        testBST.insert(new PeopleRecord("Glen;Bartolet;Metlab Testing Services;8739 Hudson St;Vashon;King;WA;98070;206-697-5796;206-389-1482;glen_bartolet@hotmail.com;http://www.metlabtestingservices.com;05/18/1985"));
        testBST.insert(new PeopleRecord("Marcia;France;Solove, Robert A Esq;49440 Dearborn St;Norwalk;Fairfield;CT;6854;203-461-1949;203-938-2557;zona@hotmail.com;http://www.soloverobertaesq.com;12/29/1997"));
        testBST.insert(new PeopleRecord("Lizette;Stem;Edward S Katz;501 N 19th Ave;Cherry Hill;Camden;NJ;8002;856-487-5412;856-702-3676;lizette.stem@aol.com;http://www.edwardskatz.com;03/18/1962"));
        testBST.insert(new PeopleRecord("Viva;Toelkes;Mark Iv Press Ltd;4284 Dorigo Ln;Chicago;Cook;IL;60647;773-446-5569;773-352-3437;viva.toelkes@gmail.com;http://www.markivpressltd.com;04/03/1996"));
        testBST.insert(new PeopleRecord("Hubert;Walthall;Dee, Deanna;95 Main Ave #2;Barberton;Summit;OH;44203;330-903-1345;330-566-8898;hubert@walthall.org;http://www.deedeanna.com;11/17/1973"));

        //printing out the tree visualization
        System.out.println("BST STRUCTURE:");
        testBST.printBST();

        // Print tree info
        int[] info = testBST.getInfo();
        System.out.println("\nTree Statistics:");
        System.out.println("  Total nodes: " + info[0]);
        System.out.println("  Tree height: " + info[1]);

        System.out.println("--------------------------------------------------------------------------------- ");
        System.out.println("----------------------------------------------------------------------------------");
       
}
}






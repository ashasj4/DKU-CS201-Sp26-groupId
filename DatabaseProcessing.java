import java.io.File;                  // Import the File class
import java.io.FileNotFoundException; // Import this class to handle errors
import java.util.Scanner;             // Import the Scanner class to read text files
import java.util.Arrays;		


class DatabaseProcessing{

	//Pseudocode:
	//1. load the file, extract each line from it
	//2. use each string line to create a PeopleRecord object
	//3. add each PeopleRecord object to the BST tree
	//4. get info
	public static void loadData(String file){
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
		System.out.println(Arrays.toString(node.getInfo())); //info of BST    

	}

	public static void main(String[] args){
		loadData("people.txt");
	}
}
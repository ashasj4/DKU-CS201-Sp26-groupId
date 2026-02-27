import java.util.*;

// MinHeap class using arraylist
class MyHeap{
	private ArrayList<PeopleRecord> heap;

    //Constructor to initialize heap arraylist
    public MyHeap() {
        heap = new ArrayList<PeopleRecord>();
    }

    public ArrayList get_heap_array(){
    	return heap;
    }

    //returns the index of the parent node in arraylist
    private int parent(int i) {return (i - 1) / 2;}

    //returns the index of the left child node in arraylist
    private int leftChild(int i) {return 2 * i + 1;}

    // returns the index of the right child node in arraylist
    private int rightChild(int i) {return 2 * i + 2;}

    // Swaps the elements at indices i and j in arraylist
    private void swap(int i, int j) {
        PeopleRecord temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }


    // Inserts a new value into the heap tree

    public void insert(PeopleRecord new_value) {
        // Add new person object at the end of the heap arraylist
        heap.add(new_value); 
        // Get the index of the new value, store it in a variable
        int currentIndex = heap.size() - 1; 

        // heapify up when children are smaller than parent nodes
        // when the child is smaller than the parent(given names), compareTo method returns a neg number
        while (currentIndex > 0 && heap.get(currentIndex).compareTo(heap.get(parent(currentIndex)))<0) {
            // Swap with parent if current value is less
            this.swap(currentIndex, parent(currentIndex)); 
            // Move up to the parent index
            currentIndex = parent(currentIndex); 
        }
    }

    public void heapifydown (int ind, int size){
    	while (leftChild(ind) < size) { //ensure that nodes exist in tree

			    int left = leftChild(ind); // store left child in var
			    int right = rightChild(ind); // store right child in var

			    // assume left child is smaller for now
			    int smallerChild = left;

			    // if right child exists and is smaller than left child
			    if (right < size &&
			        heap.get(right).compareTo(heap.get(left)) < 0) {
			        smallerChild = right; //update smaller child
			    }

			    // if current is already smaller than smallest child, stop
			    if (heap.get(ind).compareTo(heap.get(smallerChild)) <= 0) {
			        break;
			    }

			    // otherwise swap with smaller child
			    swap(ind, smallerChild);
			    ind = smallerChild; //update current index
			}
    }

    // pseudocode:
    //check index of deleted element:
    //	if no children --> remove 
    //	if 1 child --> swap with child and remove
    //  if 2 children or more --> swap with last element, delete, and heapify down
  
    public void delete(PeopleRecord deleted_value) {
        // 
        int ind = heap.indexOf(deleted_value); //get index of intended deleted value

        if(ind!=-1){ //if deleted_value exists in the tree

        //if indices of children>size, then no children
        // if it is a single node tree and we want to delete root 
        if ( this.leftChild(ind)>=heap.size() || (heap.size()==1 && ind==0) ){
        	heap.remove(ind);
        }
        
        else if (this.leftChild(ind) == heap.size() - 1){ //one child (last 2 nodes)
        	this.swap(ind, leftChild(ind)); //swap last 2 nodes
        	ind = leftChild(ind); 
        	heap.remove(ind); //remove new last node
        }

        else{ //2+ children
        	this.swap(ind, heap.size()-1); //swap element to delete with last element
        	heap.remove(heap.size()-1); //delete last element
        	//heapify down
        	heapifydown(ind, heap.size());
	
            }
        }
        else{
        	System.out.println("No such a person in the database. please insert a valid request.");
        }
    
        }

        

    public static void main(String[] args) {
        // test
        MyHeap heapy = new MyHeap();
        System.out.println("MyHeap class is ready to use! :)");
    }    
        
    }

//resources: https://www.geeksforgeeks.org/java/heap-implementation-in-java/


//package org.example;


/*
A hashtable-based, non-public class of map for storing people’s
records. You must use the quadratic probing approach for key collision handling.
Define common methods for map such as put, get, search, and delete.

Sources used:

HashMap Construction:
https://www.geeksforgeeks.org/java/internal-working-of-hashmap-java/
https://cs.smu.ca/~porter/csc/341/code/text_code/Carrano4th/29Chapter22/22.10/HashedDictionary.java2html

Quadratic Probing:
https://www.youtube.com/watch?v=KYEbsT22yHM

Deciding Standard Map Method Return Types:
https://docs.oracle.com/javase/8/docs/api/java/util/AbstractMap.html#clear--

Class description: MyHashMap implements a custom HashMap using the HashNode class and inbuilt java Arrays
* */

import java.util.ArrayList;
import java.util.Map;

public class MyHashMap<K,V> {
    private int numberOfEntries;

    private static final int defaultCapacity = 11; // required to be a prime numer
    private static final int maxCapacity = 10007; // prime num

    //This is an inner class to create nodes/objects for the HashMap
    protected class Entry<K,V>{ //using generics (standard java approach)
        //int hash;
        K key;
        V value;
        private enum States {CURRENT, REMOVED}; //defining 2 fixed constants for the state of the entry
        States state;


        Entry(K k, V v){
            key =k;
            value = v;
            state = States.CURRENT;
        }


    }
    private Entry<K,V>[] hashTable;
    public int tableSize;

    public MyHashMap(){
        this(defaultCapacity);
    }


//CONSTRUCTOR
    public MyHashMap(int initialCapacity){
        if(initialCapacity>maxCapacity){
            throw new IllegalArgumentException("Capacity too large");
        }
        numberOfEntries = 0;
        tableSize = initialCapacity;

        @SuppressWarnings("unchecked")  // required when using generic types <K,V>
        Entry<K, V>[] temp = (Entry<K, V>[]) new Entry[tableSize];
        hashTable = temp;
    }

//HASH FUNCTION
    private int hash(K key){
        int hash = key.hashCode()%tableSize;
        return hash < 0 ? hash + tableSize : hash;

    }
//HELPER FUNCTION: QUADRATIC PROBING - calculating the next index to probe
    private int quadraticProbe(int index, int attempt) {
        return (index + attempt * attempt) % tableSize;
    }
    public static void main (String[]arg){

    }

//PUT METHOD
    public void put(K key,V value){
        int originalIndex  = hash(key);
        int index = originalIndex ; //to be used for probing later
        int attempts=0;

        while(hashTable[index]!=null&& hashTable[index].state != Entry.States.REMOVED &&
                !hashTable[index].key.equals(key)){
            attempts++;
            index = quadraticProbe(originalIndex, attempts);// = (originalIndex+ (attempts*attempts)%tableSize); [the same result, just without using the helper function]//
            if(attempts>tableSize){
                throw new RuntimeException("HashMap is full");
            }
        }

        if(hashTable[index] == null|| hashTable[index].state== Entry.States.REMOVED){
            hashTable[index] = new Entry<>(key,value);
            numberOfEntries++;
        } else{
            hashTable[index].value = value;
        }


<<<<<<< HEAD
        }
//GET METHOD --> IN JAVA definition: Returns the value to which the specified key is mapped, or null if this map contains no mapping for the key
public V get(K key) {
    int originalIndex  = hash(key);//should return the supposed index of the entry in the bucket(array)
    int index = originalIndex ; //to be used for probing later
    int attempts=0;

    while(hashTable[index]!=null&& attempts<tableSize){
        if(hashTable[index].key.equals(key) && hashTable[index].state == Entry.States.CURRENT){
            return hashTable[index].value;
        }

        }

//METHODS USING GENERIC RETURN TYPES
//GET METHOD --> IN JAVA definition: Returns the value to which the specified key is mapped, or null if this map contains no mapping for the key
public V get(K key) {
    int originalIndex  = hash(key);//should return the supposed index of the entry in the bucket(array)
    int index = originalIndex ; //to be used for probing later
    int attempts=0;

    while(hashTable[index]!=null&& attempts<tableSize){
        if(hashTable[index].key.equals(key) && hashTable[index].state == Entry.States.CURRENT){
            return hashTable[index].value;
        }

        attempts++;
        index = quadraticProbe(originalIndex, attempts);// = (originalIndex+(attempts*attempts)%tableSize); [the same result, just without using the helper function]//

    }
    //System.out.println("This value was not found inside of the HashMap"); //removed print statement bcs it repeats too many times when calling Dbprocessing methods
    return null;}

    //GET ALL ENTRIES: additional helper method defined for the DatabaseProcessing class
    public ArrayList<Entry<K,V>> getAllEntries(){
        ArrayList<Entry<K,V>> entries = new ArrayList<Entry<K,V>>();
            for (int i = 0; i < tableSize; i++) {
            if (hashTable[i] != null && hashTable[i].state == Entry.States.CURRENT) {
                entries.add((hashTable[i]));
            }
        }
        return entries;
    }

//SEARCH METHOD: designing it similarly to Map's containsKey(key).
    public boolean search(K key){
        if(get(key)!=null){
            return true;
        } else{
            return false;
        }
    }

//DELETE METHOD

    public void delete(K key){
        int originalIndex  = hash(key);
        int index = originalIndex ; //to be used for probing later
        int attempts=0;

        while(hashTable[index]!=null&& attempts<tableSize){
            if(hashTable[index].key.equals(key) && hashTable[index].state == Entry.States.CURRENT){
                V deleted = hashTable[index].value;
                hashTable[index].state = Entry.States.REMOVED;
                numberOfEntries --;
            }
            attempts++;
            index = (originalIndex+ (attempts*attempts)%tableSize); //quadratic probing
            if(attempts>tableSize){
                throw new RuntimeException("Element does not exist/is already deleted");
            }
        }
    }


}


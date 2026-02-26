package org.example;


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

Class description: MyHashMap implements a custom HashMap using the HashNode class and inbuilt java Arrays
* */

public class MyHashMap {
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
    private Entry<String, PeopleRecord>[] hashTable;
    private int tableSize;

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
        Entry<String, PeopleRecord>[] temp = (Entry<String, PeopleRecord>[]) new Entry[tableSize];
        hashTable = temp;
    }

//HASH FUNCTION
    private int hash(String key){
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
    public void put(String key, PeopleRecord value){
        int originalIndex  = hash(key);
        int index = originalIndex ; //to be used for probing later
        int attempts=0;

        while(hashTable[index]!=null&& hashTable[index].state != Entry.States.REMOVED &&
                !hashTable[index].key.equals(key)){
            attempts++;
            index = (originalIndex+ (attempts*attempts)%tableSize); //quadratic probing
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

        
        }

    }
}


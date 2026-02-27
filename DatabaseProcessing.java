//package org.example;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Comparator;
import org.example.MyBST;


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

    public  ArrayList<MyHashMap<String,Integer>.Entry<String,Integer>> getMostFrequentWords(int count, int len){
        MyHashMap<String,Integer> WordFrequencyMap = new MyHashMap<>(10007);

        //File reading into HashMap key-value pairs (word = key, value = frequency)
        try (BufferedReader br = new BufferedReader(new FileReader(srcFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = new String[6];
                words = line.split(";");
                for(int i = 0; i<6;i++){
                    String currentword[] = words[i].split(" ");
                    for(int j =0; j< currentword.length;j++){
                        String word = currentword[j];
                        word = word.replaceAll("[^a-zA-Z]", "").toLowerCase();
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
    
    }

public static void main(String[] arg){

    DatabaseProcessing db = new DatabaseProcessing();
    ArrayList<MyHashMap<String, Integer>.Entry<String, Integer>> topWords =
            db.getMostFrequentWords(10, 3);

    System.out.println("Top " + 10 + " most frequent words:");
    for (MyHashMap<String, Integer>.Entry<String, Integer> entry : topWords) {
        System.out.println(entry.key + " : " + entry.value);
    }

}

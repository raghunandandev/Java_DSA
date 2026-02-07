package Trie;
import java.util.*;

public class Trie{
    static class Node{
        Node children[] = new Node[26];
        boolean eow = false;

        Node(){
            Arrays.fill(children,null);
        }
    }
    static Node root = new Node();

    public static void insert(String word){
        Node curr = root;

        for(int level = 0;level < word.length() ;level++){
            int idx = word.charAt(level) - 'a';

            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
        }

        curr.eow = true;
    }
    public static boolean search(String key){
        Node curr = root;

        for(int level = 0;level < key.length();level++){
            int idx = key.charAt(level)-'a';

            if(curr.children[idx] == null) return false;

            curr = curr.children[idx];
        }

        if(curr.eow){
            return true;
        }

        return false;
    }
    public static void main(String[] args) {
        String words[] = {"the","a","there","their","any","thee"};

        for(String word : words){
            insert(word);
        }
        boolean isPresent = search("t");
        System.out.println(isPresent);
    }
}
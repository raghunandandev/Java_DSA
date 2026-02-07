package Trie;
import java.util.*;

public class ShortestPrefix {
    static  String result[];
    static int index = 0;
    static class Node{
        Node children[] = new Node[26];
        boolean eow = false;
        int freq = 1;
        
        public Node(){
            Arrays.fill(children,null);
        }
    }
    
    public static Node root = new Node();
    
    public static void insert(String word){
        Node curr = root;
        
        for(int i=0;i<word.length();i++){
            int idx = word.charAt(i)-'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
            }else{
                curr.children[idx].freq++;
            }
            
            curr = curr.children[idx];
        }
        
        curr.eow = true;
    }
    public static void search(Node root,String ans){
        if(root == null) return;
        if(root.freq == 1){
            result[index++] = ans;
            return;
        }
        
        for(int i=0;i<root.children.length;i++){
            
            if(root.children[i] != null){
                search(root.children[i],ans+(char)(i+'a'));
            }
        }
        
    }
    
    static String[] findPrefixes(String[] arr, int N) {
        // code here
        for(String str : arr){
            insert(str);
        }
       result = new String[N];
        
        root.freq = -1;
        search(root,"");
        
        return result;
        
    }

    public static void main(String[] args) {
        String []arr = {"zebra","dog","dove","duck"};

        String ans[] = findPrefixes(arr, arr.length);
        for(String s : ans){
            System.out.println(s);
        } 
    }
}

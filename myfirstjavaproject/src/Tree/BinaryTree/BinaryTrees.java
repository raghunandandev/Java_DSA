package Tree.BinaryTree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTrees {
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree{
        static int idx = -1;

        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx] == -1){
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }
    }
    public static void preOrder(Node root){
        if(root == null){
            return;
        }
        System.out.print(root.data+" ");
        preOrder(root.left);
        preOrder(root.right);

    }
    public static void inOrder(Node root){
        if(root == null) return;

        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }

    public static void postOrder(Node root){
        if(root == null) return;

        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data+" ");
    }
    public static void levelOrder(Node root){
        if(root == null) return;

        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        q.offer(null);

        while(!q.isEmpty()){
            Node curr = q.poll();

            if(curr == null){
                System.out.println();
                if(q.isEmpty()) break;
                q.offer(null);
                
            }else{
                System.out.print(curr.data+" ");
                if(curr.left != null){
                    q.offer(curr.left);
                }
                if(curr.right != null){
                    q.offer(curr.right);
                }
            }
        }
    }
    public static void levelOrder2(Node root){
        if(root == null) return;
        Queue<Node> q = new LinkedList<>();
        q.offer(root);

        List<List<Integer>> levels = new ArrayList<>(); 

        while(!q.isEmpty()){
            List<Integer> subLevel = new ArrayList<>();
            int level = q.size();
            
            while(level-- != 0){
                if(q.peek().left != null) q.offer(q.peek().left);
                if(q.peek().right != null) q.offer(q.peek().right);
                subLevel.add(q.poll().data);
            }
            levels.add(subLevel);
        }

        for(List<Integer> list : levels){
            for(int nodes : list){
                System.out.print(nodes +" ");
            }
            System.out.println();
        }
    }
    public static int height(Node root){
        if(root == null) return 0;
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        int maxHeight = Math.max(leftHeight,rightHeight) + 1;
        return maxHeight;
    }
    public static int countNodes(Node root){
        if(root == null) return 0;

        int leftCount = countNodes(root.left);
        int rightcount = countNodes(root.right);

        return leftCount + rightcount + 1;
    }
    static class DiaInfo{
        int d,h;
        public DiaInfo(int d,int h){
            this.d = d;
            this.h = h;
        }
    }

    public static DiaInfo diameter(Node root){
        if(root == null){
            return new DiaInfo(0, 0);
        }

        DiaInfo left = diameter(root.left);
        DiaInfo right = diameter(root.right);

        int maxDia = Math.max(left.h + right.h + 1,Math.max(left.d,right.d));
        int maxHeight = Math.max(left.h,right.h) + 1;

        return new DiaInfo(maxDia, maxHeight);
    }

    public static void main(String args[]){
        int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println("PreOrder Traversal");
        preOrder(root);
        System.out.println();
        System.out.println("InOrder Traversal");
        inOrder(root);
        System.out.println();
        System.out.println("PostOrder Traversal");
        postOrder(root);
        System.out.println();
        System.out.println("LevelOrder Traversal");
        levelOrder(root);
        levelOrder2(root);
        System.out.println();
        System.out.println("height of binary tree");
        System.out.println(height(root));
        System.out.println("Number of Nodes");
        System.out.println(countNodes(root));
        System.out.println("Diameter Of Tree : length of longest path between two nodes of tree. \nIt can be in a subtree also.");
        System.out.println(diameter(root).d);
        
    }




}

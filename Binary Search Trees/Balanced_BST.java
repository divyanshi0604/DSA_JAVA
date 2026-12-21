import java.util.*;
public class Balanced_BST{
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
        }
    }

    public static void preorder(Node root){
        if(root==null){
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static Node create_BST(ArrayList<Integer> inorder, int start, int end){
        if(start>end){
            return null;
        }

        int mid=(start+end)/2;

        Node root=new Node(inorder.get(mid));
        root.left=create_BST(inorder, start, mid-1);
        root.right=create_BST(inorder, mid+1, end);

        return root;

    }
    public static void find_inorder(Node root, ArrayList<Integer> inorder){
        if(root==null){
            return;
        }
        find_inorder(root.left, inorder);
        inorder.add(root.data);
        find_inorder(root.right, inorder);
    }
    public static Node BalancedBST(Node root){
        //inorder
        ArrayList<Integer> inorder=new ArrayList<>();
        find_inorder(root, inorder);

        //create BST
        root=create_BST(inorder, 0, inorder.size()-1);
        return root;
    }
    
    public static void main(String args[]){
        Node root=new Node(8);
        root.left=new Node(6);
        root.left.left=new Node(5);
        root.left.left.left=new Node(3);
        root.right=new Node(10);
        root.right.right=new Node(11);
        root.right.right.right=new Node(12);

        root=BalancedBST(root);
        preorder(root);
    }
}
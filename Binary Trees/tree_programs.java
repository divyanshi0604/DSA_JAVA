import java.util.*;

public class tree_height{
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;

        }
    }

    //calculate max height of tree
    public static int height(Node root){
        if(root==null){
            return 0;
        }

        int lh=height(root.left);
        int rh=height(root.right);
        int height=Math.max(lh,rh) +1;
        return height;
    }

    //count of nodes of a tree
    public static int count(Node root){
        if(root==null){
            return 0;
        }

        int lc=count(root.left);
        int rc=count(root.right);
        int selfcount=lc+rc+1;
        return selfcount;

    }

    //calculate sum of all nodes
    public static int sum_nodes(Node root){
        if(root==null){
            return 0;
        }

        int leftsum=sum_nodes(root.left);
        int rightsum=sum_nodes(root.right);
        return leftsum+rightsum+root.data;
    }

    //calculate diameter of a tree
    public static int diameter(Node root){
        if(root==null){
            return 0;
        }
        int lh=height(root.left);
        int rh=height(root.right);
        int leftdiam=diameter(root.left);
        int rightdiam=diameter(root.right);
        int selfdiam=rh+lh+1;
        return Math.max(selfdiam, Math.max(leftdiam, rightdiam));
    }
    public static void main(String args[]){
        Node root=new Node(1);
        root.left=new Node(2);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right=new Node(3);
        root.right.right=new Node(6);

        System.out.println(height(root));
        System.out.println(count(root));
        System.out.println(sum_nodes(root));
        System.out.println(diameter(root));
    }
}
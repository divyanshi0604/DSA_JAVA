public class mirrorBST{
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

    public static Node Mirror_BST(Node root){
        if(root==null){
            return root;
        }
        
        Node leftMirror=Mirror_BST(root.left);
        Node rightMirror=Mirror_BST(root.right);
        root.left=rightMirror;
        root.right=leftMirror;

        return root;
    }

    public static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+ " ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void main(String args[]){
        Node root=new Node(8);
        root.left=new Node(5);
        root.left.left=new Node(3);
        root.left.right=new Node(6);
        root.right=new Node(10);
        root.right.right=new Node(11);

        root=Mirror_BST(root);
        preorder(root);
    }
}
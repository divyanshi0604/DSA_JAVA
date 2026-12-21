public class valid_BST{
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            
        }
    }
    public static Node insert(Node root, int val){
        if(root==null){
            root=new Node(val);
            return root;
        }
        if(root.data>val){
            root.left=insert(root.left, val);
        }
        else{
            root.right=insert(root.right, val);
        }

        return root;
    }
    public static void inorder(Node root){
        if(root==null){
            return;
        }

        inorder(root.left);
        System.out.print(root.data+ " ");
        inorder(root.right);
        
    }

    public static boolean validBST(Node root, Node max, Node min){
        if(root==null){
            return true;
        }

        if(min!=null && root.data<=min.data){
            return false;
        }
        else if(max!=null && root.data>=max.data){
            return false;
        }
        return validBST(root.left, root, min) && validBST(root.right, max, root);
    }
    public static void main(String args[]){
        int values[]={5,3,8,1,4};
        Node root=null;

        for(int i=0; i<values.length; i++){
            root=insert(root, values[i]);
        }

       System.out.print(validBST(root, null, null));
    }
}
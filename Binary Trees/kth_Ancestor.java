public class kth_Ancestor{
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

    public static int kthAncestor(Node root, int n, int k){
        if(root==null){
            return -1;
        }

        if(root.data==n){
            return 0;
        }

        int leftancestor=kthAncestor(root.left, n, k);
        int rightancestor=kthAncestor(root.right, n, k);

        if(leftancestor==-1 && rightancestor==-1){
            return -1;
        }
        int max=Math.max(leftancestor, rightancestor);
        if(max+1==k){
            return root.data;
        }

        return max+1;

    }
    public static void main(String args[]){
        Node root=new Node(1);
        root.left=new Node(2);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right=new Node(3);
        root.right.right=new Node(6);

        int n=5;
        int k=2;
        

        System.out.println(kthAncestor(root, n, k));
    }
}
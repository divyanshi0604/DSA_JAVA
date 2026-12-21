public class minimun_dist_bw_nodes{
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

    //calculaate lca
    public static Node lca(Node root, int n1, int n2){
        if(root==null|| root.data==n1 || root.data==n2 ){
            return root;
        }

        Node leftlca=lca(root.left, n1, n2);
        Node rightlca=lca(root.right, n1, n2);

        if(leftlca==null){
            return rightlca;
        }
        else if(rightlca==null){
            return leftlca;
        }
        else if(leftlca!=null && rightlca!=null){
            return root;
        }

        return root;
    }
    public static int findDist(Node root, int n){
        if(root==null){
            return -1;
        }

        if(root.data==n){
            return 0;
        }

        int leftdist=findDist(root.left, n);
        int rightdist=findDist(root.right, n);

        if(leftdist==-1 && rightdist==-1){
            return -1;
        }
        else if(leftdist==-1){
            return rightdist+1;
        }
        else{
            return leftdist+1;
        }
    }
    public static int minDist(Node root, int n1, int n2){
        Node lca=lca(root, n1, n2);
        int leftdist=findDist(lca, n1);
        int rightdist=findDist(lca, n2);

        return leftdist+rightdist;


    }
    public static void main(String args[]){
        Node root=new Node(1);
        root.left=new Node(2);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right=new Node(3);
        root.right.right=new Node(6);

        int n1=4;
        int n2=6;

        
        System.out.println(lca(root, n1, n2).data);

        System.out.println(minDist(root, n1, n2));
    }

}
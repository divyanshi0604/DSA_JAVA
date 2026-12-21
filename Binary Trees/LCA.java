import java.util.*;
public class LCA{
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
    public static boolean path(Node root, ArrayList<Node> path, int n){
        if(root==null){
            return false;
        }

        path.add(root);
        if(root.data==n){
            return true;
        }

        boolean foundINleft=path(root.left, path, n);
        boolean foundINright=path(root.right, path, n);

        if (foundINleft || foundINright){
            return true;
        }

        path.remove(path.size()-1);
        return false;
    }
    public static Node lca(Node root, int n1, int n2){
        ArrayList<Node> path1=new ArrayList<>();
        ArrayList<Node> path2=new ArrayList<>();

        path(root, path1, n1); //calculate path of n1 and n2 from root
        path(root, path2, n2);

        int i=0;
        for(; i<path1.size() && i<path2.size(); i++){   //find lca
            if(path1.get(i)!=path2.get(i)){  //jaha data alag ho jaye waha break
                break;
            }

             //curr i jaha break hua, usse pehle wala i jo common tha
        }
        return path1.get(i-1);
        
    }

    //approach 2
    public static Node lca2(Node root, int n1, int n2){
        if(root==null|| root.data==n1 || root.data==n2 ){
            return root;
        }

        Node leftlca=lca2(root.left, n1, n2);
        Node rightlca=lca2(root.right, n1, n2);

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
    public static void main(String args[]){
        Node root=new Node(1);
        root.left=new Node(2);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right=new Node(3);
        root.right.right=new Node(6);

        int n1=4;
        int n2=6;

        System.out.print(lca(root, n1, n2).data);
        System.out.print(lca2(root, n1, n2).data);
    }
}
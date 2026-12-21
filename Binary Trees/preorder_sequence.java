import java.util.*;
public class preorder_sequence{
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

        static class BinaryTree{
            static int idx=-1;
            public static Node buildTree(int node[]){
                idx++;
                if(node[idx]==-1){
                    return null;
                }

                Node newnode =new Node(node[idx]);
                newnode.left=buildTree(node);
                newnode.right=buildTree(node);

                return newnode;

            }

            public static void preorder(Node root){
            
                if(root==null){
                    return;
                }
                System.out.println(root.data);
                preorder(root.left);
                preorder(root.right);
            }

            public static void inorder(Node root){
                if(root==null){
                    return;
                }
                inorder(root.left);
                System.out.println(root.data);
                inorder(root.right);
            }

            public static void postorder(Node root){
                if(root==null){
                    return;
                }
                postorder(root.left);
                postorder(root.right);
                System.out.println(root.data);
            }

            public static void levelOrder(Node root){
                if(root==null){
                    return;
                }

                Queue<Node> q=new LinkedList<>();
                q.add(root);
                q.add(null);

                while(!q.isEmpty()){
                    Node currnode=q.remove();
                    if(currnode==null){
                        System.out.println();
                       if(q.isEmpty()){
                        break;
                       }
                       else{
                        q.add(null);
                       }
                    }
                    else{
                        System.out.print(currnode.data);
                        if(currnode.left!=null){
                            q.add(currnode.left);
                        }
                        if(currnode.right!=null){
                            q.add(currnode.right);
                        }
                    }
                }
            }

        }
    public static void main(String args[]){
        int node[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree=new BinaryTree();
        Node root=tree.buildTree(node);
        

        tree.preorder(root);

        tree.inorder(root);

        tree.postorder(root);

        tree.levelOrder(root);
    }
}
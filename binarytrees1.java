public class binarytrees1 {
    
    public static void main(String[] args) {
        //A node can have 0,1,2 children
        //A node with 0 children is called leaf node
        //A node with 2 children is called full node
        //A node with 1 child is called half node
       Node a=new Node(3);
       Node b=new Node(4);
       Node c=new Node(2);  
       Node d=new Node(-1);
       Node e=new Node(1);
       Node f=new Node(6);
       Node g=new Node(9);
       a.left=b;a.right=c;
       b.left=d;b.right=e;
       c.left=f;c.right=g;
       display(a);     
       System.out.println(size(a));
       System.out.println(sum(a));
       System.out.println(product(a));
       System.out.println(max(a));
         System.out.println(min(a));
    System.out.println(height(a));
        System.out.println(levels(a));
    }
    public static void display(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        display(root.left);
        display(root.right);
    }
    public static int size(Node root){
        if(root==null) return 0;
        int left=size(root.left);
        int right=size(root.right);
        return left+right+1;
    }
    //Sum of values of binary tree
    public static int sum(Node root){
         if(root==null) return 0;
        int left=sum(root.left);
        int right=sum(root.right);
        return left+right+root.data;
    }
    //product of non zero values of binary tree
    public static int product(Node root){
        if(root==null) return 1;
        int left=product(root.left);
        int right=product(root.right);
        if(root.data==0) return left*right;
        return left*right*root.data;
    }
    public static int max(Node root){
        if(root==null) return Integer.MIN_VALUE;
        int left=max(root.left);
        int right=max(root.right);
        return Math.max(root.data,Math.max(left,right));
    }
    public static int min(Node root){
        if(root==null) return Integer.MAX_VALUE;
        int left=min(root.left);
        int right=min(root.right);
        return Math.min(root.data,Math.min(left,right));
    }
    public static int height(Node root){
        if(root==null) return -1;
        int left=height(root.left);
        int right=height(root.right);
        return Math.max(left,right)+1;
    }
    public static int levels(Node root){
        if(root==null) return 0;
        int left=levels(root.left);
        int right=levels(root.right);
        return Math.max(left,right)+1;
    }
    //DFS TRAVERSALS IN A BINARY TREE
}
class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
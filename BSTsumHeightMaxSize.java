
// Find (sum,Height,Max,size) in Binary Search Tree



public class SizeMaxSumHeight {

    public static class Node {
        int data;
        Node left;
        Node right ;

        Node(int d){
            this.data = d;

        }
    }

    public static int size(Node root){
            if(root == null)
                return 0;

            return 1 + size(root.left)+size(root.right);
    }
    public static int sum(Node root){
        if(root == null){
            return 0;
        }
        return root.data + sum(root.left) + sum(root.right);
    }
    public static int max(Node root){
        if(root== null){
            return 0;
        }
        int a = root.data;
        int b = max(root.left);
        int c = max(root.right);
        return Math.max(a,Math.max(b,c));
    }
    public static int height(Node root){
        if(root == null){
            return 0;
        }
        return 1+ Math.max(height(root.left) ,height(root.right));
    }

    static void main() {
    Node root = new Node(2);
    Node a = new Node(4);
    Node b = new Node(10);

    root.left = a;
    root.right = b;

    Node c = new Node(6);
    Node d = new Node(5);
    a.left = c;
    a.right = d;

    Node e = new Node(11);
    b.right = e;
    Node f = new Node(9);
    b.left = f;


        System.out.println(size(root));
        System.out.println(sum(root));
        System.out.println(max(root));
        System.out.println(height(root));

    }
}
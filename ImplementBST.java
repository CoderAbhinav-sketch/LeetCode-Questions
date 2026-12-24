// Implement Binary Tree Code 

public class jva {
  public static   class Node {
        int data;
        Node left;
        Node Right;

        Node(int d){
            this.data = d;
            this.left =  null;
            this.Right = null;
        }

    }
    public static void display(Node root){
      // Base Case
        if(root == null){
            return ;
        }
        System.out.print(root.data+ "->");
      if(root.left!= null)  System.out.print(root.left.data +" ");
      if(root.Right!= null)  System.out.print(root.Right.data +" ");
        System.out.println();

        display(root.left);
        display(root.Right);
    }

    static void main() {
    Node root =  new Node(2);
        Node a = new Node (4);
        Node b = new Node(10);

        root.left = a;
        root.Right = b;

        Node c = new Node (6);
        Node d =  new Node (5);
        a.left = c;
        a.Right = d;
        Node e = new Node(11);
        b.Right = e;
        display(root);

    }
}
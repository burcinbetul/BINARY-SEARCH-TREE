public class BinaryTree {
    Node root;

    public BinaryTree() {
        root = null;
    }

    public Node insert(Node root, int data) {
        if (root == null) {
            return root = new Node(data);
        }
        if (data < root.data) {
            root.left = insert(root.left, data);
        } else if (data > root.data) {
            root.right = insert(root.right, data);
        }
        return root;
    }

    public void insert(int data){
        root = insert(root,data);
    }

    public  Node remove(Node root, int data) {
        if (root == null) return null;
        if (data > root.data) {
            root.right = remove(root.right, data);
        } else if (data < root.data) {
            root.left = remove(root.left, data);
        } else {
            if (root.right == null && root.left == null) {
                return null;
            } else if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            } else {
                Node max = maxNode(root.left);
                root.data = max.data;
                root.left = remove(root.left, max.data);
            }
        }
        return root;

    }

    public void remove(int data){
        root = remove(root,data);
    }

        public Node maxNode (Node root){
            Node temp = root;
            while (temp.right != null) {
                temp = temp.right;
            }
            return temp;
        }

        public boolean search(int data){
        Node temp = root;
        while (temp != null){
            if(data == temp.data){
                return true;
            } else if (data < temp.data){
                temp = temp.left;
            }
            else{
                temp = temp.right;
            }
        }
        return false;
        }

        public void inOrder(Node root){
        if(root != null){
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
        }
        }
}

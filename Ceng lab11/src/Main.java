//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();
        bt.insert(50);
        bt.insert(40);
        bt.insert(60);
        bt.insert(80);
        bt.insert(10);
        bt.insert(20);
        bt.insert(70);
        bt.insert(100);
        bt.inOrder(bt.root);
        System.out.println();
        System.out.println("Root of the tree: " + bt.root.data);
        bt.remove(50);
        bt.inOrder(bt.root);
        System.out.println();
        System.out.println("Root of the tree: " + bt.root.data);
        System.out.println(bt.search(20));

    }
}
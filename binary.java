public class BinaryTreeExample {
    // Представляет собой отдельный узел дерева
    static class Node {
        int key;
        Node left, right;

        public Node(int item) {
            key = item;
            left = right = null;
        }
    }

    // Корневой узел дерева
    static Node root;

    // Метод для вставки новых узлов
    public void insert(int key) {
        root = insertRec(root, key);
    }

    /* Рекурсивный вспомогательный метод для вставки */
    Node insertRec(Node root, int key) {
        if (root == null) {
            root = new Node(key);
            return root;
        }

        if (key < root.key)
            root.left = insertRec(root.left, key);
        else if (key > root.key)
            root.right = insertRec(root.right, key);

        return root;
    }

    // Выводит содержимое дерева в порядке сортировки
    public void inorder() {
        inorderRec(root);
    }

    /* Вспомогательный метод для обхода дерева */
    void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.key + " ");
            inorderRec(root.right);
        }
    }

    // Основной метод для тестирования
    public static void main(String[] args) {
        BinaryTreeExample tree = new BinaryTreeExample();

        /* заполнение дерева элементами */
        tree.insert(50);
        tree.insert(30);
        tree.insert(20);
        tree.insert(40);
        tree.insert(70);
        tree.insert(60);
        tree.insert(80);

        // Выводим элементы дерева в порядке сортировки
        tree.inorder(); // Должно вывести: 20 30 40 50 60 70 80
    }
}
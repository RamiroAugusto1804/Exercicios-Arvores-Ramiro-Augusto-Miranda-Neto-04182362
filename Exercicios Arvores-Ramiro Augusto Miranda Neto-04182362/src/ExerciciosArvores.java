// Aluna: (Ramiro Augusto Miranda Neto-04182362)
// Disciplina: Estrutura de Dados
// Professora: Samara Souza
// Aula 05 e 06 - Exercícios de Árvores Binárias e AVL

public class ExerciciosArvores {

    public static void main(String[] args) {
        
        // RESPOSTAS TEÓRICAS DAS QUESTÕES
        

        System.out.println("===== EXERCÍCIOS DE ÁRVORES =====");

        // Primeira árvore (com raiz 2)
        System.out.println("01 - 3º elemento do percurso EM-ORDEM: 5");
        System.out.println("02 - 5º elemento do percurso PÓS-ORDEM: 7");
        System.out.println("03 - 1º elemento do percurso PRÉ-ORDEM: 2");
        System.out.println("04 - Soma do 6º e do 7º elemento do percurso PRÉ-ORDEM: 16");

        // Segunda árvore (com raiz 50)
        System.out.println("05 - Último elemento do percurso PÓS-ORDEM: 50");
        System.out.println("06 - Soma do primeiro e último elementos do percurso EM-ORDEM: 120");

        System.out.println("\n===== COMPARAÇÃO: ÁRVORE BINÁRIA DE BUSCA x ÁRVORE AVL =====");

       
        // INSERÇÃO DOS ELEMENTOS NA ÁRVORE
        
        int[] elementos = {1, 2, 3, 10, 4, 5, 9, 7, 8, 6};

        // Árvore Binária de Busca normal
        BinarySearchTree bst = new BinarySearchTree();
        for (int valor : elementos) {
            bst.insert(valor);
        }

        System.out.println("\nPercurso Pré-Ordem da Árvore Binária de Busca:");
        bst.preOrder(bst.root); 

        // Árvore AVL (balanceada automaticamente)
        AVLTree avl = new AVLTree();
        for (int valor : elementos) {
            avl.root = avl.insert(avl.root, valor);
        }

        System.out.println("\n\nPercurso Pré-Ordem da Árvore AVL:");
        avl.preOrder(avl.root); 
    }
}


// CLASSE DO NÓ (USADA POR AMBAS AS ÁRVORES)

class Node {
    int value;
    int height;
    Node left, right;

    Node(int v) {
        value = v;
        height = 1;
    }
}


// ÁRVORE BINÁRIA DE BUSCA (NORMAL)

class BinarySearchTree {
    Node root;

    Node insertRec(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }
        if (value < root.value)
            root.left = insertRec(root.left, value);
        else if (value > root.value)
            root.right = insertRec(root.right, value);
        return root;
    }

    void insert(int value) {
        root = insertRec(root, value);
    }

    void preOrder(Node node) {
        if (node != null) {
            System.out.print(node.value + " ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }
}


// ÁRVORE AVL (BALANCEADA)

class AVLTree {
    Node root;

    int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    int balance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    Node rotateRight(Node y) {
        Node x = y.left;
        Node t2 = x.right;
        x.right = y;
        y.left = t2;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        return x;
    }

    Node rotateLeft(Node x) {
        Node y = x.right;
        Node t2 = y.left;
        y.left = x;
        x.right = t2;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        return y;
    }

    Node insert(Node node, int value) {
        if (node == null)
            return new Node(value);

        if (value < node.value)
            node.left = insert(node.left, value);
        else if (value > node.value)
            node.right = insert(node.right, value);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = balance(node);

       
        if (balance > 1 && value < node.left.value)
            return rotateRight(node);

        
        if (balance < -1 && value > node.right.value)
            return rotateLeft(node);

       
        if (balance > 1 && value > node.left.value) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

    
        if (balance < -1 && value < node.right.value) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    void preOrder(Node node) {
        if (node != null) {
            System.out.print(node.value + " ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }
}
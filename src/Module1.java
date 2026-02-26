
import java.util.*;

// AVL Tree for storing locations
class AVLTree {
    class Node {
        String location;
        int height;
        Node left, right;

        Node(String location) {
            this.location = location;
            this.height = 1;
        }
    }

    Node root;

    int height(Node node) {
        if (node == null) return 0;
        return node.height;
    }

    int getBalance(Node node) {
        if (node == null) return 0;
        return height(node.left) - height(node.right);
    }

    Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    Node insert(Node node, String location) {
        if (node == null) return new Node(location);

        if (location.compareTo(node.location) < 0) {
            node.left = insert(node.left, location);
        } else if (location.compareTo(node.location) > 0) {
            node.right = insert(node.right, location);
        } else {
            return node; // Duplicate locations not allowed
        }

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // Left Left Case
        if (balance > 1 && location.compareTo(node.left.location) < 0) {
            return rightRotate(node);
        }

        // Right Right Case
        if (balance < -1 && location.compareTo(node.right.location) > 0) {
            return leftRotate(node);
        }

        // Left Right Case
        if (balance > 1 && location.compareTo(node.left.location) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left Case
        if (balance < -1 && location.compareTo(node.right.location) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    Node deleteNode(Node node, String location) {
        if (node == null) return node;

        if (location.compareTo(node.location) < 0) {
            node.left = deleteNode(node.left, location);
        } else if (location.compareTo(node.location) > 0) {
            node.right = deleteNode(node.right, location);
        } else {
            if ((node.left == null) || (node.right == null)) {
                Node temp = null;
                if (temp == node.left) {
                    temp = node.right;
                } else {
                    temp = node.left;
                }

                if (temp == null) {
                    temp = node;
                    node = null;
                } else {
                    node = temp;
                }
            } else {
                Node temp = minValueNode(node.right);
                node.location = temp.location;
                node.right = deleteNode(node.right, temp.location);
            }
        }

        if (node == null) return node;

        node.height = Math.max(height(node.left), height(node.right)) + 1;

        int balance = getBalance(node);

        // Left Left Case
        if (balance > 1 && getBalance(node.left) >= 0) {
            return rightRotate(node);
        }

        // Left Right Case
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Right Case
        if (balance < -1 && getBalance(node.right) <= 0) {
            return leftRotate(node);
        }

        // Right Left Case
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    void inorder(Node node, List<String> locations) {
        if (node != null) {
            inorder(node.left, locations);
            locations.add(node.location);
            inorder(node.right, locations);
        }
    }

    boolean search(Node node, String location) {
        if (node == null) return false;

        if (location.equals(node.location)) {
            return true;
        }

        if (location.compareTo(node.location) < 0) {
            return search(node.left, location);
        } else {
            return search(node.right, location);
        }
    }
}

class Graph {
    private Map<String, List<String>> adjList;
    private Map<String, Integer> locationIndices;
    private int[][] adjMatrix;
    private List<String> locations;

    public Graph() {
        adjList = new HashMap<>();
        locationIndices = new HashMap<>();
        locations = new ArrayList<>();
        adjMatrix = new int[100][100]; // Max 100 locations
    }

    public void addLocation(String location) {
        if (!adjList.containsKey(location)) {
            adjList.put(location, new ArrayList<>());
            locationIndices.put(location, locations.size());
            locations.add(location);
            System.out.println("Location '" + location + "' added successfully.");
        } else {
            System.out.println("Location already exists!");
        }
    }

    public void removeLocation(String location) {
        if (adjList.containsKey(location)) {
            adjList.remove(location);
            locations.remove(location);
            locationIndices.remove(location);

            // Remove all edges connected to this location
            for (List<String> edges : adjList.values()) {
                edges.remove(location);
            }

            System.out.println("Location '" + location + "' removed successfully.");
        } else {
            System.out.println("Location not found!");
        }
    }

    public void addRoad(String source, String destination) {
        if (adjList.containsKey(source) && adjList.containsKey(destination)) {
            if (!adjList.get(source).contains(destination)) {
                adjList.get(source).add(destination);
                adjList.get(destination).add(source); // Undirected graph

                // Update adjacency matrix
                int srcIndex = locationIndices.get(source);
                int destIndex = locationIndices.get(destination);
                adjMatrix[srcIndex][destIndex] = 1;
                adjMatrix[destIndex][srcIndex] = 1;

                System.out.println("Road added between '" + source + "' and '" + destination + "'.");
            } else {
                System.out.println("Road already exists!");
            }
        } else {
            System.out.println("One or both locations not found!");
        }
    }

    public void removeRoad(String source, String destination) {
        if (adjList.containsKey(source) && adjList.containsKey(destination)) {
            adjList.get(source).remove(destination);
            adjList.get(destination).remove(source);

            // Update adjacency matrix
            int srcIndex = locationIndices.get(source);
            int destIndex = locationIndices.get(destination);
            adjMatrix[srcIndex][destIndex] = 0;
            adjMatrix[destIndex][srcIndex] = 0;

            System.out.println("Road removed between '" + source + "' and '" + destination + "'.");
        } else {
            System.out.println("One or both locations not found!");
        }
    }

    public void displayConnections() {
        System.out.println("\n--- All Connections ---");
        for (String location : adjList.keySet()) {
            System.out.print(location + " is connected to: ");
            List<String> connections = adjList.get(location);
            if (connections.isEmpty()) {
                System.out.print("No connections");
            } else {
                for (int i = 0; i < connections.size(); i++) {
                    System.out.print(connections.get(i));
                    if (i < connections.size() - 1) {
                        System.out.print(", ");
                    }
                }
            }
            System.out.println();
        }
    }

    // BFS Traversal using Queue
    public void bfsTraversal(String start) {
        if (!adjList.containsKey(start)) {
            System.out.println("Start location not found!");
            return;
        }

        System.out.println("\nBFS Traversal from '" + start + "':");

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.print(current + " ");

            for (String neighbor : adjList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // DFS Traversal using Stack
    public void dfsTraversal(String start) {
        if (!adjList.containsKey(start)) {
            System.out.println("Start location not found!");
            return;
        }

        System.out.println("\nDFS Traversal from '" + start + "':");

        Stack<String> stack = new Stack<>();
        Set<String> visited = new HashSet<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            String current = stack.pop();

            if (!visited.contains(current)) {
                visited.add(current);
                System.out.print(current + " ");

                for (String neighbor : adjList.get(current)) {
                    if (!visited.contains(neighbor)) {
                        stack.push(neighbor);
                    }
                }
            }
        }
        System.out.println();
    }
}

class Module1 {
    private AVLTree locationTree;
    private Graph cityGraph;
    private Scanner scanner;

    public Module1() {
        locationTree = new AVLTree();
        cityGraph = new Graph();
        scanner = new Scanner(System.in);

        // Add some initial locations
        addInitialLocations();
    }

    private void addInitialLocations() {
        String[] locations = {"Colombo", "Kandy", "Galle", "Jaffna", "Negombo"};
        for (String loc : locations) {
            locationTree.root = locationTree.insert(locationTree.root, loc);
            cityGraph.addLocation(loc);
        }

        // Add some initial roads
        cityGraph.addRoad("Colombo", "Kandy");
        cityGraph.addRoad("Colombo", "Galle");
        cityGraph.addRoad("Kandy", "Negombo");
    }

    public void run() {
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addLocation();
                    break;
                case 2:
                    removeLocation();
                    break;
                case 3:
                    addRoad();
                    break;
                case 4:
                    removeRoad();
                    break;
                case 5:
                    cityGraph.displayConnections();
                    break;
                case 6:
                    performBFS();
                    break;
                case 7:
                    performDFS();
                    break;
                case 8:
                    displayTreeLocations();
                    break;
                case 9:
                    System.out.println("Returning to Main Menu...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n--- SMART CITY ROUTE PLANNER ---");
        System.out.println("1. Add Location");
        System.out.println("2. Remove Location");
        System.out.println("3. Add Road");
        System.out.println("4. Remove Road");
        System.out.println("5. Display All Connections");
        System.out.println("6. BFS Traversal");
        System.out.println("7. DFS Traversal");
        System.out.println("8. Display All Locations (AVL Tree)");
        System.out.println("9. Back to Main Menu");
        System.out.print("Enter your choice: ");
    }

    private void addLocation() {
        System.out.print("Enter location name: ");
        String location = scanner.nextLine();
        locationTree.root = locationTree.insert(locationTree.root, location);
        cityGraph.addLocation(location);
    }

    private void removeLocation() {
        System.out.print("Enter location name to remove: ");
        String location = scanner.nextLine();

        if (locationTree.search(locationTree.root, location)) {
            locationTree.root = locationTree.deleteNode(locationTree.root, location);
            cityGraph.removeLocation(location);
        } else {
            System.out.println("Location not found!");
        }
    }

    private void addRoad() {
        System.out.print("Enter source location: ");
        String source = scanner.nextLine();
        System.out.print("Enter destination location: ");
        String dest = scanner.nextLine();
        cityGraph.addRoad(source, dest);
    }

    private void removeRoad() {
        System.out.print("Enter source location: ");
        String source = scanner.nextLine();
        System.out.print("Enter destination location: ");
        String dest = scanner.nextLine();
        cityGraph.removeRoad(source, dest);
    }

    private void performBFS() {
        System.out.print("Enter start location for BFS: ");
        String start = scanner.nextLine();
        cityGraph.bfsTraversal(start);
    }

    private void performDFS() {
        System.out.print("Enter start location for DFS: ");
        String start = scanner.nextLine();
        cityGraph.dfsTraversal(start);
    }

    private void displayTreeLocations() {
        System.out.println("\n--- All Locations (AVL Tree) ---");
        List<String> locations = new ArrayList<>();
        locationTree.inorder(locationTree.root, locations);

        if (locations.isEmpty()) {
            System.out.println("No locations available.");
        } else {
            for (int i = 0; i < locations.size(); i++) {
                System.out.println((i + 1) + ". " + locations.get(i));
            }
        }
    }
}
import java.util.*;

class SortingAlgorithms {

    // Bubble Sort
    public long bubbleSort(int[] arr) {
        long startTime = System.nanoTime();

        int n = arr.length;
        int[] temp = arr.clone();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (temp[j] > temp[j + 1]) {
                    int tempVal = temp[j];
                    temp[j] = temp[j + 1];
                    temp[j + 1] = tempVal;
                }
            }
        }

        long endTime = System.nanoTime();
        return (endTime - startTime) / 1000000; // Convert to milliseconds
    }

    // Merge Sort
    public long mergeSort(int[] arr) {
        long startTime = System.nanoTime();

        int[] temp = arr.clone();
        mergeSortHelper(temp, 0, temp.length - 1);

        long endTime = System.nanoTime();
        return (endTime - startTime) / 1000000;
    }

    private void mergeSortHelper(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSortHelper(arr, left, mid);
            mergeSortHelper(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // Quick Sort
    public long quickSort(int[] arr) {
        long startTime = System.nanoTime();

        int[] temp = arr.clone();
        quickSortHelper(temp, 0, temp.length - 1);

        long endTime = System.nanoTime();
        return (endTime - startTime) / 1000000;
    }

    private void quickSortHelper(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSortHelper(arr, low, pi - 1);
            quickSortHelper(arr, pi + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}

class Module2 {
    private Scanner scanner;
    private SortingAlgorithms sorter;

    public Module2() {
        scanner = new Scanner(System.in);
        sorter = new SortingAlgorithms();
    }

    public void run() {
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    manualInput();
                    break;
                case 2:
                    randomDataset();
                    break;
                case 3:
                    System.out.println("Returning to Main Menu...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n--- DATA SORTER ---");
        System.out.println("1. Enter numbers manually");
        System.out.println("2. Generate random dataset");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter your choice: ");
    }

    private void manualInput() {
        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " numbers:");

        for (int i = 0; i < n; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }

        compareSortingAlgorithms(arr);
    }

    private void randomDataset() {
        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(1000); // Random numbers between 0-999
        }

        System.out.println("\nGenerated random dataset:");
        printArray(arr);

        compareSortingAlgorithms(arr);
    }

    private void compareSortingAlgorithms(int[] original) {
        System.out.println("\n--- SORTING RESULTS ---");

        // Bubble Sort
        int[] arr1 = original.clone();
        long bubbleTime = sorter.bubbleSort(arr1);
        System.out.println("Bubble Sort Time: " + bubbleTime + " ms");

        // Merge Sort
        int[] arr2 = original.clone();
        long mergeTime = sorter.mergeSort(arr2);
        System.out.println("Merge Sort Time: " + mergeTime + " ms");

        // Quick Sort
        int[] arr3 = original.clone();
        long quickTime = sorter.quickSort(arr3);
        System.out.println("Quick Sort Time: " + quickTime + " ms");

        // Display comparison table
        displayComparisonTable(bubbleTime, mergeTime, quickTime);

        // Ask if user wants to see sorted output
        System.out.print("\nDo you want to see the sorted output? (1-Yes, 2-No): ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.println("\nSorted by Bubble Sort:");
            printArray(arr1);
            System.out.println("\nSorted by Merge Sort:");
            printArray(arr2);
            System.out.println("\nSorted by Quick Sort:");
            printArray(arr3);
        }
    }

    private void displayComparisonTable(long bubble, long merge, long quick) {
        System.out.println("\n--- PERFORMANCE COMPARISON TABLE ---");
        System.out.println("+---------------+----------+");
        System.out.println("| Algorithm     | Time(ms) |");
        System.out.println("+---------------+----------+");
        System.out.printf("| Bubble Sort   | %8d |\n", bubble);
        System.out.printf("| Merge Sort    | %8d |\n", merge);
        System.out.printf("| Quick Sort    | %8d |\n", quick);
        System.out.println("+---------------+----------+");

        // Find fastest algorithm
        long fastest = Math.min(bubble, Math.min(merge, quick));
        if (fastest == bubble) {
            System.out.println("Fastest: Bubble Sort");
        } else if (fastest == merge) {
            System.out.println("Fastest: Merge Sort");
        } else {
            System.out.println("Fastest: Quick Sort");
        }
    }

    private void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
import java.util.*;

class SearchingAlgorithms {

    // Linear Search
    public long linearSearch(int[] arr, int target) {
        long startTime = System.nanoTime();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                long endTime = System.nanoTime();
                return (endTime - startTime) / 1000000;
            }
        }

        long endTime = System.nanoTime();
        return (endTime - startTime) / 1000000;
    }

    // Binary Search
    public long binarySearch(int[] arr, int target) {
        long startTime = System.nanoTime();

        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                long endTime = System.nanoTime();
                return (endTime - startTime) / 1000000;
            }

            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        long endTime = System.nanoTime();
        return (endTime - startTime) / 1000000;
    }
}

class Module3 {
    private Scanner scanner;
    private SortingAlgorithms sorter;
    private SearchingAlgorithms searcher;

    public Module3() {
        scanner = new Scanner(System.in);
        sorter = new SortingAlgorithms();
        searcher = new SearchingAlgorithms();
    }

    public void run() {
        System.out.println("\n--- ALGORITHM PERFORMANCE ANALYZER ---");
        analyzePerformance();
    }

    private void analyzePerformance() {
        int[] sizes = {100, 500, 1000};
        Random random = new Random();

        System.out.println("\nGenerating random datasets of different sizes...");

        // Table for Searching Algorithms
        System.out.println("\n--- SEARCHING ALGORITHMS PERFORMANCE ---");
        System.out.println("+----------------+----------+----------+----------+");
        System.out.println("| Algorithm      | 100      | 500      | 1000     |");
        System.out.println("+----------------+----------+----------+----------+");

        // Test Linear Search
        System.out.print("| Linear Search  |");
        for (int size : sizes) {
            int[] arr = generateRandomArray(size);
            int target = random.nextInt(1000);

            // Sort array for binary search
            int[] sortedArr = arr.clone();
            sorter.mergeSort(sortedArr);

            long time = searcher.linearSearch(arr, target);
            System.out.printf(" %8d |", time);
        }
        System.out.println();

        // Test Binary Search
        System.out.print("| Binary Search  |");
        for (int size : sizes) {
            int[] arr = generateRandomArray(size);
            int target = random.nextInt(1000);

            // Sort array for binary search
            int[] sortedArr = arr.clone();
            sorter.mergeSort(sortedArr);

            long time = searcher.binarySearch(sortedArr, target);
            System.out.printf(" %8d |", time);
        }
        System.out.println();
        System.out.println("+----------------+----------+----------+----------+");

        // Table for Sorting Algorithms
        System.out.println("\n--- SORTING ALGORITHMS PERFORMANCE ---");
        System.out.println("+----------------+----------+----------+----------+");
        System.out.println("| Algorithm      | 100      | 500      | 1000     |");
        System.out.println("+----------------+----------+----------+----------+");

        // Test Bubble Sort
        System.out.print("| Bubble Sort    |");
        for (int size : sizes) {
            int[] arr = generateRandomArray(size);
            long time = sorter.bubbleSort(arr);
            System.out.printf(" %8d |", time);
        }
        System.out.println();

        // Test Merge Sort
        System.out.print("| Merge Sort     |");
        for (int size : sizes) {
            int[] arr = generateRandomArray(size);
            long time = sorter.mergeSort(arr);
            System.out.printf(" %8d |", time);
        }
        System.out.println();

        // Test Quick Sort
        System.out.print("| Quick Sort     |");
        for (int size : sizes) {
            int[] arr = generateRandomArray(size);
            long time = sorter.quickSort(arr);
            System.out.printf(" %8d |", time);
        }
        System.out.println();
        System.out.println("+----------------+----------+----------+----------+");

        System.out.println("\nAnalysis Complete!");
        System.out.println("Note: Times are in milliseconds");
        System.out.println("- Bubble Sort: O(n²) - Slow for large datasets");
        System.out.println("- Merge Sort: O(n log n) - Consistent performance");
        System.out.println("- Quick Sort: O(n log n) - Fast average case");
        System.out.println("- Linear Search: O(n) - Simple but slower for large datasets");
        System.out.println("- Binary Search: O(log n) - Fast but requires sorted array");
    }

    private int[] generateRandomArray(int size) {
        int[] arr = new int[size];
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(1000);
        }

        return arr;
    }
}
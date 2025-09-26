import java.util.Scanner;

public class SortingMenu {  // Property of Team 7 - IT21S3

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("*************************************");
        System.out.println("*    Welcome to Sorting Machine!    *");
        System.out.println("*            by Team 7              *");
        System.out.println("*             IT21S3                *");
        System.out.println("*************************************");

        // Step 1: Input array size
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        // Step 2: Input array elements
        System.out.println("Enter " + size + " elements: ");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        // Step 3: Choose sorting algorithm
        System.out.println("\nChoose a sorting algorithm: ");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("3. Merge Sort");
        System.out.println("4. Shell Sort");
        System.out.println("5. Insertion Sort");

        int choice = sc.nextInt();

        // Step 4: Nested switch for algorithm choice
        switch (choice) {
            case 1:
                bubbleSort(arr);
                System.out.print("Final Sorted Array (Bubble Sort): ");
                printArray(arr);
                break;

            case 2:
                selectionSort(arr);
                System.out.print("Final Sorted Array (Selection Sort): ");
                printArray(arr);
                break;

            case 3:
                mergeSort(arr, 0, arr.length - 1);
                System.out.print("Final Sorted Array (Merge Sort): ");
                printArray(arr);
                break;

            case 4:
                shellSort(arr);
                System.out.print("Final Sorted Array (Shell Sort): ");
                printArray(arr);
                break;

            case 5:
                insertionSort(arr);
                System.out.print("Final Sorted Array (Insertion Sort): ");
                printArray(arr);
                break;

            default:
                System.out.println("Invalid choice.");
        }

        sc.close();
    }

    // ---------- Method for Bubble Sort ----------
    public static void bubbleSort(int[] arr) {
        System.out.println("\nBubble Sort Visualization:");
        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            // print array state after each pass
            System.out.print("Pass " + (i + 1) + ": ");
            printArray(arr);

            if (!swapped) break;
        }
    }

    // ---------- Method for Selection Sort ----------
    public static void selectionSort(int[] arr) {
        System.out.println("\nSelection Sort Visualization:");
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            // find smallest element in the unsorted part
            for (int x = i + 1; x < n; x++) {
                if (arr[x] < arr[minIndex]) {
                    minIndex = x;
                }
            }

            // swap only if needed
            if (minIndex != i) {
                int temp = arr[minIndex];
                arr[minIndex] = arr[i];
                arr[i] = temp;
            }

            // print array state after each pass
            System.out.print("Pass " + (i + 1) + ": ");
            printArray(arr);
        }
    }

    // ---------- Method for Merge Sort ----------
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            // Show dividing step
            System.out.print("Dividing: ");
            printSubArray(arr, left, mid);
            System.out.print(" and ");
            printSubArray(arr, mid + 1, right);
            System.out.println();

            // Recursive calls
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            // Merge the two halves
            merge(arr, left, mid, right);

            // Show merging step
            System.out.print("Merge it into: ");
            printSubArray(arr, left, right);
            System.out.println();
        }
    }

    // ---------- Method for Shell Sort ----------
    public static void shellSort(int[] arr) {
        System.out.println("\nShell Sort Visualization:");
        int n = arr.length;
        int pass = 1;

        int h = 1;
        while (h < n / 3) {
            h = 3 * h + 1; 
        }

        while (h > 0) {
            for (int i = h; i < n; i++) {
                int temp = arr[i];
                int j = i;
                boolean moved = false;

                while (j >= h && arr[j - h] > temp) {
                    arr[j] = arr[j - h];
                    j -= h;
                    moved = true;
                }

                arr[j] = temp;

                if (moved) {
                    System.out.print("Pass " + (pass++) + ": ");
                    printArray(arr);
                }
            }
            h = (h - 1) / 3; 
        }
    }

    // ---------- Method for Insertion Sort ----------
    public static void insertionSort(int[] arr) {
        System.out.println("\nInsertion Sort Visualization:");
        int n = arr.length;
        int step = 1;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            System.out.println("Pass " + step++ + ": Consider key = " + key + " (index " + i + ")");

            while (j >= 0 && arr[j] > key) {
                System.out.println("  Compare: " + arr[j] + " > " + key +
                                   " --> shift " + arr[j] +
                                   " from index " + j + " to index " + (j + 1));
                arr[j + 1] = arr[j];
                System.out.print("  Array now: ");
                printArray(arr);
                j--;
            }

            arr[j + 1] = key;
            System.out.println("  Insert key = " + key + " at index " + (j + 1));
            System.out.print("Array after insertion: ");
            printArray(arr);
            System.out.println("-------------------------");
        }
    }

    // ---------- Method for merging elements for Merge Sort ----------
    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i++];
            } else {
                arr[k] = R[j++];
            }
            k++;
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // ---------- Method for printing the sub array for Merge Sort ----------
    public static void printSubArray(int[] arr, int left, int right) {
        System.out.print("[");
        for (int i = left; i <= right; i++) {
            System.out.print(arr[i]);
            if (i < right) System.out.print(" ");
        }
        System.out.print("]");
    }

    // ---------- Method for printing the array ----------
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}

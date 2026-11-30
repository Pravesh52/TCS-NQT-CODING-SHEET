
public class FindMedian {
    public static void main(String[] args) {

        int arr[] = {5, 2, 8, 1, 3, 4};

        // Sorting array using Bubble Sort
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        int n = arr.length;

        if (n % 2 == 1) {
            System.out.println("Median = " + arr[n / 2]);
        } else {
            double median = (arr[n / 2 - 1] + arr[n / 2]) / 2.0;
            System.out.println("Median = " + median);
        }
    }
}

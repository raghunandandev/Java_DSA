package Arrays;

public class MedianOfSortedArray2 {
    public static void main(String args[]) {
        int nums1[] = { 1, 3, 5 };
        int nums2[] = { 2, 4, 6, 8 };
        int m = nums1.length;
        int n = nums2.length;
        int arr3[] = new int[m + n];
        int i, j;
        for (i = 0; i < m; i++) {
            arr3[i] = nums1[i];
        }

        for (j = m, i = 0; j < m + n; j++, i++) {
            arr3[j] = nums2[i];
        }
        for (i = 1; i < m + n; i++) {
            for (j = 0; j < i; j++) {
                if (arr3[i] < arr3[j]) {
                    int t = arr3[i];
                    arr3[i] = arr3[j];
                    arr3[j] = t;

                }
            }
        }
        double med;
        if ((m + n) % 2 == 0) {
            med = (arr3[(m + n) / 2] + arr3[((m + n) / 2) - 1]) / 2.0;
            System.out.println(med);
        } else if ((m + n) % 2 != 0) {
            med = (double) arr3[((m + n) / 2)];
            System.out.println(med);
        }

    }
}

package Arrays;

public class MaxArea {
    public static int Maxar(int[] height) {
        int max_diff = 0;
        int max_value = 0;
        int max_area = 0;
        for (int i = 0; i < height.length; i++) {

            for (int j = i + 1; j < height.length; j++) {

                if (height[j] <= height[i]) {
                    if (max_area < (j - i) * height[j]) {
                        max_area = (j - i) * height[j];
                    }
                }
            }
        }
        return max_area;
    }
}
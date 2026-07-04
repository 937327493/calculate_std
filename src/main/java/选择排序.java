public class 选择排序 {
    public static void main(String[] args) {
        int[] arrays = new int[] {5, 6, 1, -1, 0, 12, 8};

        int temp = 0, indexTemp = 0;

        for (int i = 0; i < arrays.length - 1; i++) {
            temp = arrays[i];
            indexTemp = i;
            for (int j = i + 1; j < arrays.length; j++) {
                if (arrays[j] < temp) {
                    temp = arrays[j];
                    indexTemp = j;
                }
            }
            // TODO 这里没必要，直接交换即可
            if (i != indexTemp) {
                for (int k = indexTemp; k > i; k--) {
                    arrays[k] = arrays[k - 1];
                }
            }

            arrays[i] = temp;
        }

        for (int array : arrays) {
            System.out.println(array);
        }
    }
}

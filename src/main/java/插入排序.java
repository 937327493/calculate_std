public class 插入排序 {
    public static void main(String[] args) {
        // 从第二个位置开始把该位置上的数字插到前面已排序序列中的合适位置,只需要找到前边第一个小于等于该数字的下标即可
        int[] arrays = new int[] {5, 6, 1, -1, 0, 12, 8};

        if (arrays.length == 1) {
            //直接返回
        }

        int temp = 0, index = 0;

        for (int i = 1; i < arrays.length; i++) {
            temp = arrays[i];
            for (int j = i - 1; j >= 0; j--) {
                if (arrays[j] <= temp) {
                    index = j + 1;
                    break;
                }

                if (j == 0) {
                    index = 0;
                    break;
                }
            }

            for (int indexAfter = i; index < indexAfter; indexAfter--) {
                arrays[indexAfter] = arrays[indexAfter - 1];
            }

            arrays[index] = temp;
        }

        for (int array : arrays) {
            System.out.println(array);
        }
    }

}

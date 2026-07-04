public class 冒泡排序 {
    public static void main(String[] args) {
        int[] arrays = new int[] {5, 6, 1, -1, 0, 12, 8};
        int temp = 0;
        // 思想就是从前往后冒
        int loop = arrays.length - 1;
        while (true) {
            boolean flag = true;
            for (int i = 1; i <= loop; i++) {
                // 一点点冒出
                if (arrays[i - 1] > arrays[i]) {
                    temp = arrays[i];
                    arrays[i] = arrays[i - 1];
                    arrays[i - 1] = temp;
                    flag = false;
                }
            }

            if (flag) {
                for (int array : arrays) {
                    System.out.println(array);
                }
                break;
            }
            loop--;
        }
    }
}

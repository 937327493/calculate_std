public class 快速排序 {
    public static void main(String[] args) {
        int len = 12;
        int arr[]=new int [len];
        for(int i=0;i<len;i++) {
            arr[i]=(int) (Math.random()*100);
        }

        StringBuilder stringBuilder = new StringBuilder();
        for (int i : arr) {
            stringBuilder.append(i + ",");
        }
        System.out.println(stringBuilder);

        // 快速排序
        quickSort(arr, 0, arr.length - 1);

        for (int i : arr) {
            stringBuilder.append(i + ",");
        }
        System.out.println(stringBuilder);
    }

    private static void quickSort(int[] arr, int lo, int hi) {
        if(lo>=hi) return ;
        int partition=partitions(arr,lo,hi);
        quickSort(arr,lo,partition-1);
        quickSort(arr,partition+1,hi);
    }

    private static int partitions(int[] arr, int lo, int hi) {

        //把最左边的元素当作基准值
        int key=arr[lo];
        int left=lo; //
        int right=hi+1;
        while(true) {
            //左指针遇到>=key的值，才停下
            while(arr[++left] < key) {
                if(left==hi) break;
            }

            //右指针遇到<=key的值，才停下
            while(key < arr[--right]) {
                if(right==lo) break;
            }

            if(left>=right) {
                //扫描了所有元素，结束循环
                break;
            }else {
                //交换左右指针
                swap(arr,left,right);
            }
        }
        //right指向的值一定是小于或等于key值，所以交换key和右指针的值
        swap(arr,lo,right);
        return right;
    }

    private static void swap(int[] arr, int left, int right) {
        int temp = arr[left];

        arr[left] = arr[right];

        arr[right] = temp;
    }
}

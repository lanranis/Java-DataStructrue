package sort;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

public class QuickSort {
    public static void main(String[] args) {
        //int[] arr = {1,5,2,9,4,11,-1};
        int[] arr = new int[8000000];
        for (int i = 0; i <8000000; i++) {
            arr[i] = (int)(Math.random() * 80000000);//生成一个[0,800000)的数
        }
        Date date1 = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss:SSS");
        String date1Str = simpleDateFormat.format(date1);
        System.out.println("开始时间："+date1Str);

        quickSort(arr,0,arr.length-1);

        Date date2 = new Date();
        String date2Str = simpleDateFormat.format(date2);
        System.out.println("结束时间："+date2Str);

        //quickSort(arr,0,arr.length-1); //arr[0] 表示第一次循环的基准数
        //System.out.println(Arrays.toString(arr));
    }


    //快速排序
    public static void quickSort(int[] s, int l, int r) {
        int i = l, j = r, x ; // x 表示基准数
        //当 l 与 r 相等时，表示左递归或者右递归结束，左边的数组或者右边的数组已经排序结束
        if (l < r) {

            x = s[l]; // !!!注意这里：要注意l < r 时才赋值，要不会越界

            //Swap(s[l], s[(l + r) / 2]); //将中间的这个数和第一个数交换（当将中间数作为基准数的时候）

            while (i < j) {
                while (i < j && s[j] >= x) // 从右向左找第一个小于x的数
                    j--;
                if (i < j) //找到小于 x 的数，放到它的左边
                    s[i++] = s[j];

                while (i < j && s[i] < x) // 从左向右找第一个大于等于x的数
                    i++;
                if (i < j)//找到大于 x 的数，放到它的右边
                    s[j--] = s[i];
            }
            // i == j 表示基准数的下标
            s[i] = x;
            quickSort(s, l, i - 1); // 递归调用
            quickSort(s, i + 1, r);
        }
    }
}










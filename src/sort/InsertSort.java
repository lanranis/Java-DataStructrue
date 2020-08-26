package sort;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

public class InsertSort {
    public static void main(String[] args) {
        //int arr[] = {1,4,-1,9,0};
        int arr[] = new int[80000];
        for (int i = 0; i <80000; i++) {
            arr[i] = (int)(Math.random() * 8000000);//生成一个[0,800000)的数
        }

        Date date1 = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss:SSS");
        String date1Str = simpleDateFormat.format(date1);
        System.out.println("开始时间："+date1Str);

        insertSort(arr);

        Date date2 = new Date();
        String date2Str = simpleDateFormat.format(date2);
        System.out.println("结束时间："+date2Str);

        //System.out.println(Arrays.toString(arr));
    }

    public static void insertSort(int[] arr){
        int insertValue; //表示要进行插入的值
        int insertIndex;//表示有序表最后的元素的下标

        for (int i = 1; i < arr.length; i++) {
             insertValue = arr[i];
             insertIndex = i-1; //[0,i-1] 就是当前的有序表

            //查找插入的位置，找到小于 insertValue 值的后一位的位置
            while (insertIndex >= 0 && insertValue < arr[insertIndex]) {
                arr[insertIndex + 1] = arr[insertIndex];
                insertIndex--;
            }
            //退出循环，表示找到了位置 insertValue >= arr[insertIndex]
            arr[insertIndex + 1] = insertValue;
        }
    }
}

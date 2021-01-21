package sort;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

public class SelectSort {
    public static void main(String[] args) {
        //int arr[] = {1,4,-1,9,0};
        int arr[] = new int[80000];
        for (int i = 0; i <80000 ; i++) {
            arr[i] = (int)(Math.random() * 800000);//生成一个[0,800000)的数
        }

        Date date1 = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
        String date1Str = simpleDateFormat.format(date1);
        System.out.println("开始时间："+date1Str);

        selectSort(arr);

        Date date2 = new Date();
        String date2Str = simpleDateFormat.format(date2);
        System.out.println("结束时间："+date2Str);

        //System.out.println(Arrays.toString(arr));
    }

    public static void selectSort(int[] arr){

        int min ; //表示每次遍历的最小值
        int minIndex; //表示遍历到最小值的下标

        //选择排序时间复杂度：O(n^2)
        for (int i = 0; i < arr.length - 1; i++) { //arr.length - 1 表示的是比较次数
            min = arr[i];
            minIndex = i;
            for (int j = i+1; j < arr.length; j++) { // arr.length 表示的是比较的数组结尾
                if(arr[j] < min){
                    min = arr[j];
                    minIndex = j;
                }
            }
            arr[minIndex] = arr[i];
            arr[i] = min;
        }
    }
}

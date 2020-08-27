package sort;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

public class ShellSort {
    public static void main(String[] args) {
        int[] arr2 = {8,9,1,7,2,3,5,4,6,0};
        int[] arr = new int[8000000];
        for (int i = 0; i <8000000; i++) {
            arr[i] = (int)(Math.random() * 80000000);//生成一个[0,800000)的数
        }

        Date date1 = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss:SSS");
        String date1Str = simpleDateFormat.format(date1);
        System.out.println("开始时间："+date1Str);

        shellSort2(arr);

        Date date2 = new Date();
        String date2Str = simpleDateFormat.format(date2);
        System.out.println("结束时间："+date2Str);

        shellSort2(arr2);
        System.out.println(Arrays.toString(arr2));
    }

    //使用 交换法 进行希尔排序 效率低
    public static void shellSort(int[] arr){

        int temp = 0;

        //进行增量分组，整组被分为 gap 个组，当 gap = 1，表示整个数组被分为一组
        for(int gap = arr.length/2;gap > 0;gap /= 2){
            //从第 gap 个元素开始，逐个对其所在的组进行直接插入排序
            for(int i = gap;i < arr.length; i++){
                //遍历各组中所有元素（共 gap 组），步长 gap
                for(int j = i - gap; j >= 0; j -= gap){
                    if(arr[j] > arr[j + gap]){
                        temp = arr[j];
                        arr[j] = arr[j+gap];
                        arr[j+gap] = temp;
                    }
                }
            }
           // System.out.println(Arrays.toString(arr));
        }
    }

    //使用 移位法 进行希尔排序 效率极高
    public static void shellSort2(int[] arr) {
        int temp = 0;
        int j = 0 ;

        //进行增量分组，整组被分为 gap 个组，当 gap = 1，表示整个数组被分为一组
        for (int gap = arr.length / 2; gap > 0; gap /= 2) {
            //从第 gap 个元素开始，逐个对其所在的组进行直接插入排序
            for (int i = gap; i < arr.length; i++) {

                temp = arr[i];
                j = i - gap; //[0,i-gap]  就是当前的有序表，其中间隔步长为 gap

                while(j >= 0 && temp < arr[j]){
                    arr[j + gap] = arr[j];
                    j -= gap;
                }
                arr[j+gap] = temp;
            }

        }
    }
}

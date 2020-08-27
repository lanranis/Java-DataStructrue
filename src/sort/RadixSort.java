package sort;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class RadixSort {
    public static void main(String[] args) {
        //int[] arr2 = {8,49,11,7,20,3,5,4,600,1110};
        int[] arr = new int[1000000];
        for (int i = 0; i <1000000; i++) {
            arr[i] = (int)(Math.random() * 8000000);//生成一个[0,800000)的数
        }
        Date date1 = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss:SSS");
        String date1Str = simpleDateFormat.format(date1);
        System.out.println("开始时间："+date1Str);

        radixSort(arr);

        Date date2 = new Date();
        String date2Str = simpleDateFormat.format(date2);
        System.out.println("结束时间："+date2Str);

        //System.out.println(Arrays.toString(arr2));
    }

    public static void radixSort(int[] arr){
        //定义一个二维数组表示十个桶
        //为了防止溢出，每个桶的大小定义为 arr.length
        //基数排序是使用空间换时间的经典算法
        int[][] bucket = new int[10][arr.length];
        int[] bucketIndex = new int[10]; //每个桶装入的数的个数
        int max = arr[0];
        for(int l = 0;l<arr.length;l++)
            if(max < arr[l])
                max = arr[l];
        int maxLength = (max + "").length();


       for(int i = 0,n=1;i < maxLength ;i++,n *= 10){

            for(int j = 0;j < arr.length;j++){
                //取出每个数对应的个位数
                int digit = arr[j] /n % 10;

                //放入对应的桶中
                bucket[digit][bucketIndex[digit]++] = arr[j];
            }

            int index = 0;
            //遍历每个桶，将每个桶中的数据放入原数组中
            for(int k = 0;k < bucketIndex.length;k++){
                if(bucketIndex[k] != 0){
                    for(int m = 0;m < bucketIndex[k];m++){
                        //从桶中取出数据放入原数组中
                        arr[index++] = bucket[k][m];
                    }
                }
                bucketIndex[k] = 0;
            }
       }
    }
}

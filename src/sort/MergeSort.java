package sort;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

public class MergeSort {
    public static void main(String[] args) {
        //int[] arr = {1,7,3,9,0,2,4,6,8,5};
        int[] arr = new int[8000000];
        int[] temp = new int[8000000];
        for (int i = 0; i <8000000; i++) {
            arr[i] = (int)(Math.random() * 80000000);//生成一个[0,800000)的数
        }

        Date date1 = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss:SSS");
        String date1Str = simpleDateFormat.format(date1);
        System.out.println("开始时间："+date1Str);

        //归并排序第 1 种写法：
        //mergeSort(arr,temp,0,arr.length-1);
        //归并排序第 2 种写法：
        //int[] array = mergeSort2(arr,0,arr.length-1);
        //归并排序第 3 种写法：
        mergeSort3(arr,temp,0,arr.length-1);

        Date date2 = new Date();
        String date2Str = simpleDateFormat.format(date2);
        System.out.println("结束时间："+date2Str);

        //System.out.println(Arrays.toString(arr));
    }


    //归并排序第 1 种写法（第三种的简写）：
    public static void mergeSort(int[] arr,int[] temp,int left,int right){
        if(left < right) {
            //分
            int mid = (left + right) / 2;
            mergeSort(arr, temp,left, mid);
            mergeSort(arr, temp,mid + 1, right);

            // int[] temp = new int[right+1];//定义临时数组  注意：不要在此声明临时数组，要不会消耗大量时间
            int lIndex = left;     //定义左序列的初始下标
            int rIndex = mid + 1;  //定义右序列的初始下标
            int index  = left;     //定义临时数组的下标

            //将两个序列的数比较大小后放入临时数组
            while(lIndex <= mid && rIndex <= right )
                temp[index++] = arr[lIndex] < arr[rIndex] ? arr[lIndex++] : arr[rIndex++];

            //将左序列剩下的数都放入临时数组
            while(lIndex <= mid)
                temp[index++] = arr[lIndex++];

            //将右序列剩下的数都放入临时数组
            while(rIndex <= right)
                temp[index++] = arr[rIndex++];

            //将排好序的临时数组存入
            for (int i = left; i <= right; i++)
                arr[i] = temp[i];
        }
    }

    //归并排序第 2 种写法：
    public static int[] mergeSort2(int[] nums, int l, int h) {
        if (l == h)
            return new int[] { nums[l] };

        int mid = l + (h - l) / 2;
        int[] leftArr = mergeSort2(nums, l, mid); //左有序数组
        int[] rightArr = mergeSort2(nums, mid + 1, h); //右有序数组
        int[] newNum = new int[leftArr.length + rightArr.length]; //新有序数组

        int m = 0, i = 0, j = 0;
        while (i < leftArr.length && j < rightArr.length)
            newNum[m++] = leftArr[i] < rightArr[j] ? leftArr[i++] : rightArr[j++];

        while (i < leftArr.length)
            newNum[m++] = leftArr[i++];
        while (j < rightArr.length)
            newNum[m++] = rightArr[j++];

        return newNum;
    }

    //归并排序第 3 种写法：
    public static void mergeSort3(int sourceArr[], int tempArr[], int startIndex, int endIndex)
    {
        if(startIndex < endIndex)
        {
            int midIndex = (startIndex+startIndex) / 2;
            mergeSort3(sourceArr, tempArr, startIndex, midIndex);
            mergeSort3(sourceArr, tempArr, midIndex+1, endIndex);
            merge3(sourceArr, tempArr, startIndex, midIndex, endIndex);
        }
    }

    public static void merge3(int sourceArr[],int tempArr[], int startIndex, int midIndex, int endIndex)
    {
        int i = startIndex, j=midIndex+1, k = startIndex;

        while(i!=midIndex+1 && j!=endIndex+1)
            tempArr[k++] =  sourceArr[i] > sourceArr[j] ? sourceArr[j++] :  sourceArr[i++];

        while(i <= midIndex)
            tempArr[k++] = sourceArr[i++];
        while(j <= endIndex)
            tempArr[k++] = sourceArr[j++];

        for(i=startIndex; i<=endIndex; i++)
            sourceArr[i] = tempArr[i];
    }

}

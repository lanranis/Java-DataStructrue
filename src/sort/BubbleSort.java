package sort;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

public class BubbleSort {
    public static void main(String[] args) {

        //int arr[] = {3, 6, -1, 10, -2};
        int arr[] = new int[80000];
        for (int i = 0; i <80000 ; i++) {
            arr[i] = (int)(Math.random() * 800000);//生成一个[0,800000)的数
        }

        Date date1 = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
        String date1Str = simpleDateFormat.format(date1);
        System.out.println("开始时间："+date1Str);

        bubbleSort(arr);

        Date date2 = new Date();
        String date2Str = simpleDateFormat.format(date2);
        System.out.println("结束时间："+date2Str);
    }

    public static void bubbleSort(int[] arr){
            int temp = 0;
            boolean flag =false;  //标识变量，表示是否进行过交换

            //冒泡排序时间复杂度：O(n^2)
            for (int i = 0; i < arr.length - 1; i++) {
                for (int j = 0; j < arr.length - i - 1; j++) {
                    if (arr[j] > arr[j + 1]) {
                        flag = true;
                        temp = arr[j];
                        arr[j] = arr[j+1];
                        arr[j+1] = temp;
                    }
                }
                if(!flag){ //在一次排序中，一次交换都没有发生过
                    break;
                }
                else { //重置flag，进行下次判断
                    flag = false;
                }
            }
            //Arrays 是实现对数组操作的工具类，包含在 util 的包中，包含了各种静态方法
            //System.out.println(Arrays.toString(arr));
    }
}

package queue;

import java.util.Scanner;

public class ArrayQueueDemo {
    public static void main(String[] args) {
        ArrayQueue arrayQueue = new ArrayQueue(3);
        char key = ' ';//接受用户输入
        Scanner scanner = new Scanner(System.in);
        boolean loop = true;

        while(loop){
            System.out.println("s(show):显示队列");
            System.out.println("e(exit):退出程序");
            System.out.println("a(add):添加数据到队列");
            System.out.println("o(out):从队列中取出数据");
            System.out.println("h(head):显示队列头的数据");
            key = scanner.next().charAt(0); //接收一个字符
            switch (key) {
                case 's':
                    arrayQueue.showQueue();
                    break;
                case 'a':
                    System.out.println("输入一个数据：");
                    int data = scanner.nextInt();
                    arrayQueue.addQueue(data);
                    break;
                case 'o':
                    try{
                        int res = arrayQueue.outQueue();
                        System.out.println("取出的数据是："+res);
                    }
                    catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 'h':
                    try{
                        int res = arrayQueue.headQueue();
                        System.out.println("队列头的数据是："+res);
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 'e':
                    loop = false;
                    scanner.close();
                    System.out.println("退出程序~~~");
                    break;
                default:break;
            }
        }
    }
}

//使用数组模拟队列 - 编写一个ArrayQueue类
class ArrayQueue{
    private int maxSize;//表示数组的最大容量
    private int front; //队列头
    private  int rear; //队列尾
    private  int[] arr;//该数组用于存放数据，模拟队列

    //创建队列的构造函数
    public ArrayQueue(int arrMaxSize){
        maxSize = arrMaxSize;
        arr = new int[maxSize];
        front = -1;//指向队列头，分析出front是指向队列头的前一个位置
        rear  = -1;//指向队列尾，指向队列尾的数据
    }

    //判断队列是否满
    public boolean isFull(){
        return rear == maxSize-1;
    }

    //判断队列是否空
    public boolean isEmpty(){
        return rear == front;
    }

    //添加数据到队列
    public void addQueue(int n){
        if (isFull()){
            System.out.println("队列满，不能加入数据~");
        }
        else {
            rear++;
            arr[rear] = n;
        }
    }

    //获取队列的数据，出队列
    public int outQueue(){
        if(isEmpty()){
            //通过抛出异常
            throw new RuntimeException("队列空，不能取数据~");
        }
        front++;
        int temp = arr[front];
        arr[front] = 0;
        return temp;
    }

    //显示队列的所有数据
    public void showQueue(){
        //遍历
        if(isEmpty()){
            System.out.println("队列为空，没有数据~~");
        }
        else
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("arr[%d]=%d\n",i,arr[i]);
        }
    }

    //显示队列的头部数据
    public int headQueue(){
        if(isEmpty()){
            throw new RuntimeException("队列为空，没有数据~~");
        }
        return arr[front + 1];
    }
}

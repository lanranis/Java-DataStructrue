package stack;

import java.util.Scanner;

public class ArrayStackDemo {
    public static void main(String[] args) {
        System.out.println("测试代码：");
        ArrayStack stack = new ArrayStack(4);
        int n;
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("1.显示栈");
            System.out.println("2.入栈");
            System.out.println("3.出栈");
            System.out.println("4.退出程序");
            System.out.println("请输入您的选择：");
            n = scanner.nextInt();
            switch (n) {
                case 1:
                    stack.showStack();
                    break;
                case 2:
                    System.out.println("请输入入栈数：");
                    int value = scanner.nextInt();
                    stack.push(value);
                    break;
                case 3:
                    try{
                        int res = stack.pop();
                        System.out.println("出栈的数为："+res);
                    }
                    catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    return;
                default:
                    System.out.println("输入有误，请重新输入！");
                    break;
            }
        }
    }
}

//定义一个ArrayStack表示栈
class ArrayStack{
    private int maxSize;  //栈的大小
    private int[] stack;  //数组，数组模拟栈，数据放在该数组中
    private int top = -1; //top 表示栈顶，初始化为-1

    public ArrayStack(int maxSize) {
        this.maxSize = maxSize;
        stack = new int[this.maxSize];
    }

    //栈满
    public boolean isFull(){
        return top == maxSize - 1;
    }

    //栈空
    public boolean isEmpty(){
        return top == -1;
    }

    //入栈 push
    public void push(int value){
        if(isFull()){
            System.out.println("栈满");
            return;
        }
        top++;
        stack[top] = value;
    }

    //出栈 pop
    public int pop(){
       if(isEmpty()){
           //System.out.println("栈空");
           throw new RuntimeException("栈空");
       }
       return stack[top--];
    }

    //遍历栈  遍历时，需要从栈顶开始显示数据
    public void showStack(){
        if(isEmpty()){
            System.out.println("栈空，没有可显示的数据");
            return;
        }
        int index = top;
        while(index > -1){
            System.out.printf("stack[%d]=%d\n",index,stack[index]);
            index--;
        }
    }
}
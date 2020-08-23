package stack;

public class Calculator {
    public static void main(String[] args) {
        String expression = "1000+2*3-2*2-1";
        //创建两个栈，一个数栈，一个符号栈
        ArrayStack2 numStack = new ArrayStack2(10);
        ArrayStack2 operStack = new ArrayStack2(10);
        //定义相关变量
        int index = 0;
        int num1 = 0,num2 = 0;
        int oper = 0 ;
        int res = 0 ;
        char ch = ' ';
        int flag = 0;
        String keepNum = "";
        while(true){
            //substring()方法 返回字符串的子字符串（int beginIndex（包括）,int endIndex(不包括)）
            ch = expression.substring(index,index+1).charAt(0);//charAt返回指定索引处的字符
            if(operStack.isOper(ch)){//如果是运算符
                //判断当前的符号栈是否为空
                while(flag++ < 1)//这里修改了老师程序的bug
                if(!operStack.isEmpty()){
                    //1.如果符号栈有操作符，进行比较，若当前操作符的优先级小于等于栈中的符号，从数栈中pop两个数
                    //2.再从符号栈中pop一个符号，进行运算得到结果，结果入数栈，再将当前符号和符号栈中的符号比较
                    if(operStack.priority(ch) <= operStack.priority(operStack.peek())){
                        num1 = numStack.pop();
                        num2 = numStack.pop();
                        oper = operStack.pop();
                        res = numStack.cal(num1,num2,oper);
                        numStack.push(res);
                        flag = 0;
                    }
                    else {//当前操作符的优先级大于栈中的操作符，直接入符号栈
                        operStack.push(ch);
                    }
                }
                else{//当前符号栈为空，直接入栈
                  //  flag = false;
                    operStack.push(ch);
                }
                flag = 0;
            }
            else {//如果是数，处理多位数
                    //numStack.push(ch-48);
                //处理多位数思路：

                keepNum += ch;
                System.out.println("1."+keepNum);
                //如果ch已经是expression的最后一位，就直接入栈
                if (index == expression.length() - 1) {
                    numStack.push(Integer.parseInt(keepNum));
                }
                else{
                    //表示下一个字符是操作符,则将多位数 keepNum 入栈
                    if(operStack.isOper(expression.substring(index+1,index+2).charAt(0))){
                        numStack.push(Integer.parseInt(keepNum));
                        System.out.println("2."+keepNum);
                        keepNum = "";
                    }
                }

            }
            //判断是否扫描到最后
            index++;
            if(index >= expression.length()){
                break;
            }
        }
        //当表达式完毕，就顺序的从数栈和符号栈 pop出相应的数和符号，并计算结果
        while(true){
            if(operStack.isEmpty())
                break;
            num1 = numStack.pop();
            num2 = numStack.pop();
            oper = operStack.pop();
            res = numStack.cal(num1,num2,oper);
            numStack.push(res);
        }
        System.out.printf("表达式 %s = %d", expression,numStack.pop());
    }
}


//定义一个ArrayStack表示栈
class ArrayStack2{
    private int maxSize;  //栈的大小
    private int[] stack;  //数组，数组模拟栈，数据放在该数组中
    private int top = -1; //top 表示栈顶，初始化为-1

    public ArrayStack2(int maxSize) {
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

    //返回运算符的优先级，优先级是程序员来确定的，优先级使用数字表示
    //数字越大，优先级越高
    public int priority(int oper){
        if(oper == '*' || oper == '/'){
            return 1;
        }
        else if(oper == '+' || oper == '-'){
            return 0;
        }
        else {
            return -1;
        }
    }

    //判断是否为运算符
    public boolean isOper(char ch){
        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
    }

    public int peek(){
        return stack[top];
    }

    //计算方法
    public int cal(int num1,int num2,int oper){
        int res = 0;
        switch (oper){
            case '+':
                res = num1 + num2;
                break;
            case '-':
                res = num2 - num1;
                break;
            case '*':
                res = num1 * num2;
                break;
            case '/':
                res = num2 / num1;
                break;
            default:
                break;
        }
        return res;
    }
}












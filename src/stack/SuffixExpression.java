package stack;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

//  中缀表达式转后缀表达式
public class SuffixExpression {
    public static void main(String[] args) {

        String expression = "1+((2+3)*4)-5";
        List<String> list = getInfixList(expression);
        System.out.println(list);
        List<String> list1 = getSuffix(list);
        System.out.println(list1);
    }

    //中缀表达式转后缀表达式
    public static List<String> getSuffix(List<String> list){
        //定义两个栈
        Stack<String> s1 = new Stack<String>();
        // s2这个栈，在整个转换过程中，没有用到 pop 操作，而且后面还需要逆序输出
        // 因此比较麻烦，所以就不用Stack<String> 直接使用 List<String> s2
        // Stack<String> s2 = new Stack<String>();
        List<String> s2 = new ArrayList<String>(); //存储最终结果

        //遍历list
        for(String item : list){
            //1.如果是一个数，直接加入 s2
            if(item.matches("\\d+")){//正则表达式，表示多位数
                s2.add(item);
            }
            //2.如果是右括号，直接加入 s1
            else if(item.equals("(")){
                s1.push(item);
            }
            //3.如果是右括号“）”，则依次弹出s1栈顶的运算符，并压入 s2，直到遇到左括号为止，将这一对括号丢弃
            else if(item.equals(")")){
                while(!s1.peek().equals("(")){
                    s2.add(s1.pop());
                }
                //将左括号出栈
                s1.pop();
            }
            //4.如果是运算符
            else{
                //当 item 的优先级小于或等于栈顶运算符，将 s1 栈顶的运算符弹出并压入 s2 中
                while(s1.size() != 0 && priority(item) <= priority(s1.peek())) {
                    s2.add(s1.pop());
                }
                //最后将 item 压入栈
                s1.push(item);
            }
        }
        //将 s1 中剩余的运算符压入 s2
        while(s1.size() != 0) {
            s2.add(s1.pop());
        }
        return s2;
    }

    //返回运算符的优先级，优先级是程序员来确定的，优先级使用数字表示
    //数字越大，优先级越高
    public static int priority(String oper){
        if(oper.equals("/") || oper.equals("*")){
            return 2;
        }
        else if(oper.equals("+") || oper.equals("-")){
            return 1;
        }
        else {
            System.out.println("没有该运算符");
            return 0;
        }
    }

    public static List<String> getInfixList(String expre){
        List<String> list = new ArrayList<String>();
        int index = 0; //索引
        String num;//用来拼接数字
        char ch ; //用来存储单个字符

        while(index < expre.length())
        {
            //判断是为字符
            if((ch = expre.charAt(index)) < 48 || (ch = expre.charAt(index))>57){
                list.add(ch + "");
                index++;
            }
            //若是数，则要考虑多位数
            else{
                num = "";
                while(index < expre.length() && (ch = expre.charAt(index)) >= 48 && (ch = expre.charAt(index)) <= 57){
                    num += ch;
                    index++;
                }
                list.add(num);
            }
        }
        return list;
    }
}

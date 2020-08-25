package stack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class ReversePolishNotation {
    public static void main(String[] args) {
        //先定义逆波兰表达式
        //为了说明方便，逆波兰表达式的数字和符号使用空格隔开

        //(3+4)×5-6 => 3 4 + 5 * 6 -
        String expression = "(30+4)×5-6";
        String suffixExpression = "30 4 + 5 * 6 -";
        /**
         * 思路：
         * 1.先将 "3 4 + 5 * 6 -" => 放到 ArrayList 中 （ArrayList：动态数组）
         * 2.将 ArrayList 传递给一个方法，遍历ArrayList配合栈完成计算
         */
        //测试1
        List<String> rpnList = getListString(suffixExpression);
        int res = calculate(rpnList);
        System.out.println(expression+" 计算的结果 = "+res);

        //测试2
        //4 * 5 - 8 + 60 + 8 / 2 => 4 5 * 8 - 60 + 8 2 / +
         expression = "4 * 5 - 8 + 60 + 8 / 2";
         suffixExpression = "4 5 * 8 - 60 + 8 2 / +";

        rpnList = getListString(suffixExpression);
        res = calculate(rpnList);
        System.out.println(expression+" 计算的结果 = "+res);

        //测试3
        //通过中缀转后缀表达式后再进行计算
        expression = "4*5-8+60+8/2";
        List<String> infix  = SuffixExpression.getInfixList(expression);
        List<String> suffix = SuffixExpression.getSuffix(infix);
        rpnList = getListString(suffixExpression);
        res = calculate(rpnList);
        System.out.println(expression+" = "+res);
    }

    //将一个逆波兰表达式，依次将数据和运算符 放入 ArrayList 中
    public static List<String> getListString (String suffixExpression){
        //将 suffixExpression 分割
        String[] split = suffixExpression.split(" ");
        List<String> list = new ArrayList<String>();

        //for(String ele : split){
        //   list.add(ele);
        //}

        //该方法是将 数组转为list，不适用与基本数据类型
        list = Arrays.asList(split);
        return list;
    }

    //完成对逆波兰表达式的运算
    /**
     * 	a. 从左到右扫描，将 3 和 4 压入栈
     * 	b. 遇到 + 运算符，因此弹出 4 和 3（4 为栈顶元素，3为次顶元素），计算出3+4的值并入栈
     * 	c. 将 5 入栈
     * 	d. 接下来是 × 运算符，弹出 5 和 7 ，计算出 7 × 5 =35 ，将结果入栈
     * 	e. 将 6 入栈
     *  f. 最后是 - 运算符，计算出 35 - 6 的值，即 29 ，由此得出最终结果
     */
    public static int calculate(List<String> list){
        //创建一个栈即可
        Stack<String> stack = new Stack<String>();

        //遍历
        for(String item : list){
            //使用正则表达式 取出数
            if(item.matches("\\d+")){ //匹配多位数
                stack.push(item);
            }
            else{
                //pop两个数，运算后入栈
                int num1 = Integer.parseInt(stack.pop());
                int num2 = Integer.parseInt(stack.pop());
                int res = 0;
                if(item.equals("+")){
                    res = num1 + num2;
                }
                else if(item.equals("-")){
                    res = num2 - num1;
                }
                else if(item.equals("*")){
                    res = num1 * num2;
                }
                else if(item.equals("/")){
                    res = num2 / num1;
                }
                else{
                    throw new RuntimeException("运算符有误~~");
                }
                //转字符串 ：String r = String.valueOf(res);
                stack.push(res + "");
            }
        }

        return Integer.parseInt(stack.pop());
    }

}

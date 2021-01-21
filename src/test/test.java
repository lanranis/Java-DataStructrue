package test;

import org.w3c.dom.ls.LSOutput;

import java.util.LinkedList;

public class test {
    static String a = "a";
    static String b = "b";
    static String c = "ab";
    static String d = "a"+"b";
    static String f = a+"b";


    public static void main(String[] args) {

        System.out.println(c.equals(f));
        System.out.println(c==f);
        System.out.println("ab"==f);

        //使用 for 循环计算  T(n) = n + 1
        int total = 0;
        int end   = 100;
        for (int i = 1; i < end; i++) {
            total += i;
        }

        //直接计算 T(n) = 1
        total = (1+end)*end/2;

    }

}

package linkedList;

import java.util.Queue;
import java.util.Stack;

public class SingleLinkedListDemo {
    public static void main(String[] args) {
        System.out.println("测试链表代码~~");
        //  创建节点
        HeroNode hero1 = new HeroNode(1,"宋江","及时雨");
        HeroNode hero2 = new HeroNode(4,"卢俊义","玉麒麟");
        HeroNode hero3 = new HeroNode(7,"吴用","智多星");
        HeroNode hero4 = new HeroNode(9,"林冲","豹子头");


        //1.  创建单向链表
        SingleLinkedList List = new SingleLinkedList();
//        List.add(hero1);
//        List.add(hero2);
//        List.add(hero3);
//        List.add(hero4);

        //2.  按照编号顺序加入
        List.addByOrder(hero1);
        List.addByOrder(hero2);
        List.addByOrder(hero4);
        List.addByOrder(hero3);
        List.addByOrder(hero3);
        //  显示链表
        List.showList();

        //3.  测试修改节点的代码
        System.out.println("修改后的链表情况~~");
        HeroNode newHeroNode = new HeroNode(5,"卢卢","麒麟");
        List.update(newHeroNode);
        List.showList();

        //4.  测试删除节点的代码
//        System.out.println("删除后的链表情况~~");
//        List.delete(4);
//        List.delete(2);
//        List.showList();

        //5.  测试获取链表长度
        System.out.println("链表长度为："+List.getLength(List.getHead()));

        //6.  查找单链表中的倒数第k个节点 【新浪】
        HeroNode res = List.findLastIndexNode(List.getHead(),3);
        System.out.println("查找单链表中的倒数第k个节点 res="+res);

        //7.  单链表的反转 【腾讯】
//        System.out.println("单链表反转：");
//        List.reverseList();
//        List.showList();

        //八.  从头到尾打印链表（逆序打印单链表） 【百度】
        System.out.println("逆序打印单链表，没有改变链表的结构");
        List.reversePrint(List.getHead());

        //九.  合并两个有序的单链表，合并之后的链表依然有序
        System.out.println("合并两个有序的单链表，合并之后的链表依然有序");
        //创建节点
        HeroNode hero5 = new HeroNode(2,"公孙胜","入云龙");
        HeroNode hero6 = new HeroNode(8,"关胜","大刀");
        HeroNode hero7 = new HeroNode(11,"花荣","小李广");
        HeroNode hero8 = new HeroNode(4,"柴进","小旋风");
        //创建单链表
        SingleLinkedList List2 = new SingleLinkedList();
        List2.addByOrder(hero5);
        List2.addByOrder(hero6);
        List2.addByOrder(hero7);
        List2.addByOrder(hero8);
        System.out.println("测试第二个单链表");
        List2.showList();
        //对链表进行合并
        List2.mergeList(List.getHead(),List2.getHead());
        System.out.println("合并后的链表~~");
        List2.showList();
    }
}

class SingleLinkedList{
    //  先初始化一个头节点，头节点不要动
    private HeroNode head = new HeroNode(0,"","");

    //  一：添加节点到单向链表
    /*思路：当不考虑编号顺序时
      1.找到当前链表的最后节点
      2.将最后这个节点的next指向新的节点
    */
    public void add(HeroNode heroNode){

        //因为head节点不能动，所有我们需要一个辅助遍历 temp
        HeroNode temp = head;
        //遍历链表，找到最后
        while(true){
            if(temp.next == null){
                break;
            }
            //next是一个引用，指向下一个对象
            temp = temp.next;
        }
        //当退出了while循环时，temp就指向了链表的最后
        //将最后这个节点的next指向新的节点
       temp.next = heroNode;
    }

    //  二：第二种方式再添加英雄时，根据排名将英雄插入到指定位置
    /*  如果有这个排名，这添加失败，并给出提示*/
    public void addByOrder(HeroNode heroNode){
        HeroNode temp = head;
        boolean flag = false; //标识添加的英雄编号是否存在
        while(true){
            if(temp.next == null){//说明已经在链表的最后
                break;
            }
            if(temp.next.no > heroNode.no){//找到了插入的位置，在temp后面插入
                break;
            }
            else if(temp.next.no == heroNode.no){//说明编号存在
                flag = true;
                break;
            }
            temp = temp.next;
        }
        //判断flag的值
        if(flag){
            System.out.println("准备插入的英雄编号："+heroNode.no+" 已经存在了，不能加入 \n");
        }
        else {
            //插入到链表中
            heroNode.next = temp.next;
            temp.next = heroNode;

        }
    }

    //  三：修改节点的信息，根据no编号来修改，即no编号不能修改
    /*  根据 newHeroNode 的no来修改  */
    public void update(HeroNode newHeroNode){
        //判断链表是否为空
        if (head.next == null){
            System.out.println("链表为空~~");
            return;
        }
        HeroNode temp = head.next;
        while(true){
            if(temp == null){
                System.out.println("没有找到要编号为" + newHeroNode.no +"修改的节点~~");
                break; //表示链表遍历结束
            }
            if(temp.no == newHeroNode.no){
                temp.name = newHeroNode.name;
                temp.nickName = newHeroNode.nickName;
                return;
            }
            temp = temp.next;
        }
    }

    //  四：删除节点信息
    /*
    使用辅助节点找到待删除节点的前一个节点
    说明在比较时，是temp.next.no 和 删除的节点的no比较
    */
    public void delete(int no){
        HeroNode temp = head;
        if(head.next == null){
            System.out.println("链表为空~~");
            return;
        }
        while(true){
            if(temp.next == null){
                System.out.println("链表中没有要删除编号 "+ no +"的节点~~");
               break;
            }
            if(temp.next.no == no){
                temp.next = temp.next.next;
                break;
            }
            temp = temp.next;
        }
    }

    //  五：获取单链表节点的个数（如果是带头结点的链表，需求不统计头节点）
    /*
     head   链表的头节点
     return 返回有效节点的个数
    */
    public static int getLength(HeroNode head){
        if(head.next == null){
            return 0;
        }
        HeroNode temp = head;
        int res = 0;
        while(true){
            if(temp.next == null){
                return res;
            }
            res++;
            temp = temp.next;
        }
    }

    //  六：查找单链表中的倒数第k个节点【新浪】
    /*思路
     1.编写一个方法，接收head节点，同时接收一个index
     2.index 表示倒数第index个节点
     3.先把链表从头到尾遍历，得到链表长度  getLength
     4.得到size后，从链表的第一个开始遍历 size-index 个 ，就可以得到
     5.如果找到，返回该节点，否则返回空
     */
    public static HeroNode findLastIndexNode(HeroNode head,int index){
        //链表为空，返回null
        if(head.next == null){
            return  null;
        }
        int size = getLength(head);
        //第二次遍历，size -index 位置，就是倒数第k个节点
        //先做一个index校验
        if(index <= 0 || index >size){
            return null;
        }
        //给辅助变量赋值
        HeroNode cur = head.next;
        for (int i = 0; i < size - index; i++) {
            cur = cur.next;
        }
        return cur;
    }

    //七.  单链表的反转 【腾讯】
    /*思路
     1.先定义一个节点 reverseHead = newHeroNode();
     2.从头到尾遍历原来的链表，每遍历一个节点，就将其取出，并放在新的链表的最前端
     3.原来的链表的head.next = reverseHead.next
    */
    public void reverseList(){
        //如果当前链表为空，或者只有一个节点，无需反转直接返回
        if(head.next == null || head.next.next == null){
            return;
        }
        //定义一个辅助变量，遍历原来的链表
        HeroNode cur = head.next;
        HeroNode next = null;  //指向当前节点[cur]的下一个节点
        HeroNode reverseHead = new HeroNode(0,"","");
        //遍历原来的链表，每遍历一个节点，将其取出放在新的链表reverseHead的最前端
        while(cur != null){
            next = cur.next;            //1.先暂时保存当前节点的下一个节点
            cur.next = reverseHead.next;//2.将cur这个节点指向新的链表reverseHead的下一个节点
            reverseHead.next =cur;      //3.将reverseHead这个节点指向旧链表的当前节点
            cur =next;                  //4.让cur后移
        }
        //将head.next 指向reverseHead。next，实现单链表反转
        head.next = reverseHead.next;
    }

    //八.  从头到尾打印链表（逆序打印单链表） 【百度】
    /*思路
     1.要求：逆序打印单链表
     2.方式1：先将单链表进行反转，然后再遍历即可，但是这样做会破坏原来的单链表的结构
     3.方式2：可以利用栈这个数据结构，将各个节点压入到栈中，然后利用栈的先进后出的特点，实现逆序打印
    **/
    //  使用方式2进行遍历：
    public void reversePrint(HeroNode head){
        if(head.next == null){
            return ;  //空表，不能打印
        }
        //创建一个栈，将各个节点压入栈
        Stack<HeroNode> stack = new Stack<HeroNode>();
        HeroNode cur = head.next;
        //将链表的所有节点压入栈
        while( cur != null){
            stack.push(cur);
            cur = cur.next;
        }
        //将栈中的节点进行打印
        while(stack.size()>0){
            //pop 弹出栈最顶端的元素
            System.out.println(stack.pop());
        }
    }

    //九.  合并两个有序的单链表，合并之后的链表依然有序
    public void mergeList(HeroNode head1,HeroNode head2){
        //当链表List2为空时
        if (head2.next == null) {
            head2.next = head1.next;
            return;
        }
        if(head1.next == null){
            return;
        }
        //创建一个辅助链表和两个辅助节点
        HeroNode merge = new HeroNode(0,"","");
        HeroNode cur1 = head1.next;
        HeroNode cur2 = head2.next;
        HeroNode temp = merge;

        while (true){
            //当两个链表的当前节点都不为空
            if(cur1.next != null && cur2.next != null) {
                if (cur1.no < cur2.no) {
                    temp.next = cur1;
                    cur1 = cur1.next;
                }
                else {
                    temp.next = cur2;
                    cur2 = cur2.next;
                }
                temp = temp.next;
            }
            //List1链表的当前节点到底
            else if(cur1.next ==null && cur2.next !=null){
                temp.next = cur2;
                break;
            }
            //List2链表的当前节点到底
            else if(cur2.next ==null && cur1.next !=null){
                temp.next = cur1;
                break;
            }
        }
        head2.next = merge.next;
    }

    //  显示遍历链表
    public void showList(){
        //判断链表是否为空
        if(head.next == null){
            System.out.println("链表为空~~");
            return;
        }
        HeroNode temp = head;
        while(true){
            if(temp.next == null){
                break;
            }
            //将temp后移
            temp = temp.next;
            //输出节点信息
            System.out.println(temp.toString());
        }
        System.out.println(" ");
    }

    //  返回头节点
    public HeroNode getHead(){
        return head;
    }
}

//  定义HeroNode，每个HeroNode 对象就是一个节点
class HeroNode{
    public int no;
    public String name;
    public String nickName;
    public HeroNode next; //指向下一个节点

    //构造器
    public HeroNode(int no, String name, String nickName) {
        this.no = no;
        this.name = name;
        this.nickName = nickName;
    }

    @Override
    public String toString() {
        return "HeroNode{" +
                "no=" + no +
                ", name='" + name + '\'' +
                ", nickName='" + nickName +
                '}';
    }
}

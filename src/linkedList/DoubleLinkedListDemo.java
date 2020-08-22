package linkedList;

public class DoubleLinkedListDemo {
    public static void main(String[] args) {
        System.out.println("------双向链表的测试------");
        //  创建节点
        HeroNode2 hero1 = new HeroNode2(1,"宋江","及时雨");
        HeroNode2 hero2 = new HeroNode2(4,"卢俊义","玉麒麟");
        HeroNode2 hero3 = new HeroNode2(7,"吴用","智多星");
        HeroNode2 hero4 = new HeroNode2(9,"林冲","豹子头");


        //1.  创建单向链表
        DoubleLinkedList List = new DoubleLinkedList();
//        List.add(hero1);
//        List.add(hero2);
//        List.add(hero3);
//        List.add(hero4);
//        List.showList();

        //2.  按照编号顺序加入
        List.addByOrder(hero1);
        List.addByOrder(hero1);
        List.addByOrder(hero4);
        List.addByOrder(hero2);
        List.addByOrder(hero3);
        List.addByOrder(hero3);
        //  显示链表
        List.showList();

        //3.  测试修改节点的代码
        System.out.println("修改后的链表情况~~");
        HeroNode2 newHeroNode = new HeroNode2(4,"卢卢","麒麟");
        List.update(newHeroNode);
        List.showList();

        //4.  测试删除节点的代码
        System.out.println("删除后的链表情况~~");
        List.delete(4);
        List.delete(2);
        List.showList();
    }
}

//创建一个双向链表的类
class DoubleLinkedList{
    //  先初始化一个头节点，头节点不要动，不存放具体数据
    private HeroNode2 head = new HeroNode2(0,"","");

    //  遍历双向链表链表
    public void showList(){
        //判断链表是否为空
        if(head.next == null){
            System.out.println("链表为空~~");
            return;
        }
        HeroNode2 temp = head;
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
    public HeroNode2 getHead(){
        return head;
    }

    //  一：添加节点到单向链表
    /*思路
    */
    public void add(HeroNode2 heroNode){

        //因为head节点不能动，所有我们需要一个辅助遍历 temp
        HeroNode2 temp = head;
        //遍历链表，找到最后
        while(true){
            if(temp.next == null){
                break;
            }
            //next是一个引用，指向下一个对象
            temp = temp.next;
        }
        //当退出了while循环时，temp就指向了链表的最后
        //形成一个双向链表
        temp.next = heroNode;
        heroNode.pre = temp;
    }

    //  二：双向链表的第二种方式再添加英雄时，根据排名将英雄插入到指定位置
    /*  如果有这个排名，这添加失败，并给出提示*/
    public void addByOrder(HeroNode2 heroNode){
        HeroNode2 temp = head;
        boolean flag = false; //标识添加的英雄编号是否存在
        while(true){
            if(temp.next == null){//说明已经在链表的最后
               temp.next = heroNode;
               heroNode.pre = temp;
               break;
            }
            if(temp.next.no > heroNode.no){//找到了插入的位置，在temp后面插入
                heroNode.next = temp.next;
                heroNode.pre  = temp;
                temp.next.pre = heroNode;
                temp.next     = heroNode;
                break;
            }
            else if(temp.next.no == heroNode.no){//说明编号存在
                System.out.println("准备插入的英雄编号："+heroNode.no+" 已经存在了，不能加入");
                break;
            }
            temp = temp.next;
        }


    }

    //  三：修改节点的信息，根据no编号来修改，即no编号不能修改
    /*  根据 newHeroNode 的no来修改  */
    public void update(HeroNode2 newHeroNode){
        //判断链表是否为空
        if (head.next == null){
            System.out.println("链表为空~~");
            return;
        }
        HeroNode2 temp = head.next;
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
     1.对于双向链表，可以直接找到要删除的那个节点
     2.找到后自我删除
    */
    public void delete(int no){

        if(head.next == null){
            System.out.println("链表为空~~");
            return;
        }
        HeroNode2 temp = head.next;
        while(true){
            if(temp.next == null){
                System.out.println("链表中没有要删除编号 "+ no +"的节点~~");
                break;
            }
            if(temp.no == no){
                temp.pre.next = temp.next;
                //若是最后一个节点，就不能执行以下代码，否则出现空指针
                if(temp.next != null)
                temp.next.pre = temp.pre;
                break;
            }
            temp = temp.next;
        }
    }


}

//  定义HeroNode2，每个HeroNode2 对象就是一个节点
class HeroNode2{
    public int no;
    public String name;
    public String nickName;
    public HeroNode2 next; //指向下一个节点,默认为null
    public HeroNode2 pre;  //指向前一个节点,默认为null

    //构造器
    public HeroNode2(int no, String name, String nickName) {
        this.no = no;
        this.name = name;
        this.nickName = nickName;
    }

    @Override
    public String toString() {
        return "HeroNode2{" +
                "no=" + no +
                ", name='" + name + '\'' +
                ", nickName='" + nickName +
                '}';
    }
}
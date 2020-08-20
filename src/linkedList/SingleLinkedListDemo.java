package linkedList;

public class SingleLinkedListDemo {
    public static void main(String[] args) {
        System.out.println("测试链表代码~~");
        //创建节点
        HeroNode hero1 = new HeroNode(1,"宋江","及时雨");
        HeroNode hero2 = new HeroNode(2,"卢俊义","玉麒麟");
        HeroNode hero3 = new HeroNode(3,"吴用","智多星");
        HeroNode hero4 = new HeroNode(4,"林冲","豹子头");

        //创建单向链表
        SingleLinkedList List = new SingleLinkedList();
//        List.add(hero1);
//        List.add(hero2);
//        List.add(hero3);
//        List.add(hero4);

        //按照编号顺序加入
        List.addByOrder(hero1);
        List.addByOrder(hero2);
        List.addByOrder(hero4);
        List.addByOrder(hero3);
        List.addByOrder(hero3);
        //显示链表
        List.showList();

        //测试修改节点的代码
        System.out.println("修改后的链表情况~~");
        HeroNode newHeroNode = new HeroNode(5,"卢卢","麒麟");
        List.update(newHeroNode);
        //显示链表
        List.showList();

        //测试删除节点的代码
        System.out.println("删除后的链表情况~~");
        List.delete(4);
        List.delete(2);
        List.delete(4);
        List.delete(1);
        List.delete(3);
        //显示链表
        List.showList();
    }
}

class SingleLinkedList{
    //先初始化一个头节点，头节点不要动
    private HeroNode head = new HeroNode(0,"","");

//    一：添加节点到单向链表
//    思路：当不考虑编号顺序时
//    1.找到当前链表的最后节点
//    2.将最后这个节点的next指向新的节点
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

//    二：第二种方式再添加英雄时，根据排名将英雄插入到指定位置
//    如果有这个排名，这添加失败，并给出提示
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

    //显示遍历链表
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
    }

    //三：修改节点的信息，根据no编号来修改，即no编号不能修改
    //根据 newHeroNode 的no来修改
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


    //四：删除节点信息
    //使用辅助节点找到待删除节点的前一个节点
    //说明在比较时，是temp.next.no 和 删除的节点的no比较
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
}


//定义HeroNode，每个HeroNode 对象就是一个节点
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

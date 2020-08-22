package linkedList;

public class Josephu {
    public static void main(String[] args) {
        CircleSingleLinkedList c = new CircleSingleLinkedList();
        c.addBoy(125);
        c.showBoys();

        c.CountBoy(10,20,125);
    }
}


//创建一个环形单向链表
class CircleSingleLinkedList{
    //创建一个first节点
    private Boy first = null;
    //添加小孩节点，构建成一个环形的链表
    public void addBoy(int nums){
        //nums 数据校验
        if(nums < 1){
            System.out.println("nums的值不正确");
            return;
        }
        //辅助指针，表示在这个节点后面进行插入新的节点
        Boy curBoy = null;
        //使用for循环来创建环形链表
        for (int i = 1; i <= nums; i++) {
            //根据编号创建小孩界节点
            Boy boy = new Boy(i);
            if(i == 1){
                first = boy;
                first.setNext(first);
                curBoy = first;
            }
            curBoy.setNext(boy);
            boy.setNext(first);
            curBoy = boy;
        }
    }

    //根据用户的输入，计算小孩的出圈顺序

    /**
     *
     * @param startNo  表示从第几个小孩开始数数
     * @param countNum 表示数几下
     * @param nums     表示最初有多少小孩在圈中
     */
    public void CountBoy(int startNo,int countNum, int nums){

        //先对数据进行校验
        if(first == null || startNo < 1 || startNo >nums){
            System.out.println("参数输入有误，或者小朋友个数为0，请重新输入~~");
            return;
        }

        //创建辅助指针helper，并将这个节点指向环形链表的最后
        Boy helper = first;
        while(true){
            if(helper.getNext() == first)
                break;
            helper = helper.getNext();
        }

        //出圈之前，先将 first 和 helper 移动 startNo - 1 次 ,移动到开始数数的位置（后面复习这一段代码建议画图）
        for (int i = 0; i < startNo -1; i++) {
            first = first.getNext();
            helper = helper.getNext();
        }

        //开始出圈
        while(true){
            if(helper == first){
                break;
            }
            //将 first 和 helper 移动 countNum - 1 次 ,移动到出圈的位置
            for (int i = 0; i < countNum -1; i++) {
                first = first.getNext();
                helper = helper.getNext();
            }
            //这时候first指向的节点，就是出圈的小孩节点
            System.out.printf("小孩%d出圈\n",first.getNo());
            //出圈
            first = first.getNext();
            helper.setNext(first);
        }
        System.out.printf("最后留在圈内的小孩%d\n",first.getNo());
    }

    public void showBoys(){
        if(first == null){
            System.out.println("链表为空");
            return;
        }
        //first节点不能动，使用辅助节点
        Boy curBoy = first;
        while(true){
            System.out.printf("小孩编号 %d \n",curBoy.getNo());
            if(curBoy.getNext() == first)
                break;
            curBoy = curBoy.getNext();
        }
    }
}

//  定义Boy，每个Boy 对象就是一个节点
class Boy{
    private int no;
    private Boy next; //指向下一个节点

    //构造器
    public Boy(int no) {
        this.no = no;
    }

    public int getNo() {
        return no;
    }
    public void setNo(int no) {
        this.no = no;
    }

    public Boy getNext() {
        return next;
    }
    public void setNext(Boy next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return "HeroNode{" +
                "no=" + no+
                '}';
    }
}
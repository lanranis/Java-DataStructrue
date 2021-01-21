package sparseArray;

public class SparseArray {
    public static void main(String[] args) {
        //创建一个原始的二维数组 11*11
        //0表示没有棋子，1表示黑子，2表示蓝子
        int chessArr1 [][] = new int[11][11];
        chessArr1[1][2] = 1;
        chessArr1[2][3] = 2;

        //输出原始的二维数组
        System.out.println("原始的二维数组~~~");
        for(int[] row:chessArr1){ // 获得每一行
            for(int data: row) // 获得每一行的每一列
            System.out.printf("%d\t",data);
            System.out.println(" ");
        }

        //将二维数组 转 稀疏数组
        //1.获得有效值个数
        int sum = 0;
        for(int i = 0;i<11;i++)
            for(int j = 0;j<11;j++)
                if(chessArr1[i][j]!=0)
                    sum++;

        //2.创建对应的稀疏数组
        int sparseArr[][] = new int[sum+1][3];
        //赋值
        sparseArr[0][0] = 11;
        sparseArr[0][1] = 11;
        sparseArr[0][2] = sum;

        //3.遍历二维数组，将非0的值存放到sparseArr中
        int index = 1;
        for(int i = 0;i<11;i++){
            for(int j = 0;j<11;j++) {
                if (chessArr1[i][j] != 0) {
                    sparseArr[index][0] = i;
                    sparseArr[index][1] = j;
                    sparseArr[index][2] = chessArr1[i][j];
                    index++;
                }
            }
        }

        System.out.println("得到的稀疏数组");
        for (int i = 0; i < sparseArr.length; i++) {
            System.out.printf("%d\t%d\t%d\t\n",sparseArr[i][0],sparseArr[i][1],sparseArr[i][2]);
        }

        //将稀疏数组转为二维数组

        int chessArr2[][] = new int[sparseArr[0][0]][sparseArr[0][1]];
        for (int i = 1; i <sparseArr.length ; i++) {
            chessArr2[sparseArr[i][0]][sparseArr[i][1]]= sparseArr[i][2];
        }
        //输出回复后的二维数组
        System.out.println("恢复后的二维数组~");
        for(int[] row:chessArr2){
            for(int data: row)
                System.out.printf("%d\t",data);
            System.out.println(" ");
        }
    }
}

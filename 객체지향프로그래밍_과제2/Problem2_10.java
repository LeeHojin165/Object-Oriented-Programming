public class Problem2_10 {
    static int[][] makeArray(){
        int temp [][] = {{0,0,0,0},{0,0,0,0},{0,0,0,0},{0,0,0,0}};
        int num=0;
        int row=0;
        int col=0;
        int i=0;
        while(i<10){
            num = (int)((Math.random()*10)+1);
            row = ((int)(Math.random()*10))%4;
            col = ((int)(Math.random()*10))%4;
            if(temp[row][col]==0) {
                temp[row][col] = num;
                i++;
            }
            else continue;
        }
        return temp;
    }
    public static void main(String args[]){
        int intArray [][]=makeArray();
        for(int j=0;j<4;j++){
            for(int k=0; k<4;k++){
                System.out.print(intArray[j][k]+"  ");
            }
            System.out.print("\n");
        }
    }
}

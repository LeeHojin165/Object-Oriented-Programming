public class B {
    private static String line[]={"---","---","---","---","---","---","---","---","---","---"};
    public void show(){
        System.out.print("B>>");
        for(int i=0;i<10;i++){
            System.out.print(line[i]+" ");
        }
        System.out.print("\n");
    }
    public void push(String name,int num){
        line[num-1]= name;
    }
    public boolean del(String name){
        for(int i=0;i<10;i++){
            if(line[i].equals(name)){
                line[i]="---";
                return false;
            }
        }
        return true;
    }
}

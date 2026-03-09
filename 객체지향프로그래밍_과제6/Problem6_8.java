import java.util.HashMap;
import java.util.Scanner;
import java.util.Iterator;
import java.util.Set;

public class Problem6_8 {
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);
        HashMap<String,Integer> map = new HashMap<String,Integer>();
        System.out.println("** 포인트 관리 프로그램입니다 **");
        while(true){
            String nam;
            int po;
            System.out.print("이름과 포인터 입력>>");
            nam=scanner.next();
            if(nam.equals("그만")) break;
            po= scanner.nextInt();
            Integer val = map.get(nam);
            if(val == null)
            map.put(nam,po);
            else{
                map.remove(nam);
                map.put(nam,po+val);
            }
            Set<String> keys = map.keySet();
            Iterator<String> it = keys.iterator();
            while(it.hasNext()){
                String name = it.next();
                int point = map.get(name);
                System.out.print("("+name+","+point+")");
            }
            System.out.println();
        }
        scanner.close();
    }
}

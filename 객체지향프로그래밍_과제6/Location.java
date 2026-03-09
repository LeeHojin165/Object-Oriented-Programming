import java.util.Iterator;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Set;

public class Location {
    private String city;
    private String wi;
    private String gyu;
    public Location(String city,String wi,String gyu){
            this.city=city;
            this.wi =wi;
            this.gyu=gyu;

    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        HashMap<String,Location> map = new HashMap<String,Location>();
        Location val;
        System.out.println("도시,경도,위도를 입력하세요.");
        for(int i=0;i<4;i++) {
            String cityinf;
            String[] str =new String[3];
            System.out.print(">>");
            cityinf = scanner.nextLine();
            str =  cityinf.split(", ");
            val=new Location(str[0],str[1],str[2]);
            map.put(str[0],val);
        }
        System.out.println("------------------------------------");
        Set<String> keys =map.keySet();
        Iterator<String> it = keys.iterator();
        while(it.hasNext()){
            String city =it.next();
            val = map.get(city);
            System.out.println(val.city+" "+val.wi+" "+val.gyu);
        }
        System.out.println("------------------------------------");
        while(true){
            System.out.print("도시 이름>>");
            String key= scanner.next();
            val = map.get(key);
            if(key.equals("그만")) break;
            else if(val == null) {
                System.out.println(key + "는 없습니다.");
                continue;
            }
            else{
                System.out.println(val.city+" "+val.wi+" "+val.gyu);
            }
        }
        scanner.close();
    }
}

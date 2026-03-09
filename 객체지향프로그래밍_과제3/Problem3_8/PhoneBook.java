import java.util.Scanner;
public class PhoneBook {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("인원수>>");
        int num = scanner.nextInt();
        Phone[] obj = new Phone[num];
        for(int i=0;i<num;i++){
            obj[i] = new Phone();
            obj[i].name = scanner.next();
            obj[i].tel = scanner.next();
        }
        System.out.println("저장되었습니다...");
        while(true){
            System.out.print("검색할 이름>>");
            String search = scanner.next();
            if(search.equals("그만")) break;
            int cham=0;
            for(int i=0; i<num; i++){
                if(search.equals(obj[i].name)){
                    System.out.println(obj[i].name+"의 번호는 "+obj[i].tel+" 입니다.");
                    cham++;
                }
            }
            if(cham == 0) System.out.println(search+" 이 없습니다.");
        }
    }
}

import java.util.Scanner;
public class DicApp {
    public static void main(String[] args){
        Dictionary a =  new Dictionary();
        Scanner scanner = new Scanner(System.in);
        System.out.println("한영 단어 검색 프로그램입니다.");
        while(true) {
            System.out.print("한글 단어?");
            String kword = scanner.next();
            if(kword.equals("그만")) break;
            System.out.println(a.kor2Eng(kword));
        }
    }
}

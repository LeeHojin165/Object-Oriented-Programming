import java.util.Scanner;
public class Problem5_8 {
    public static void main(String args[]){
        Scanner scanner = new Scanner(System.in);
        System.out.println("문자열을 입력하세요. 빈칸이나 있어도 되고 영어 한글 모두 됩니다.");
        String str = scanner.nextLine();
        int num = str.length();
        for(int i=1; i<num+1;i++){
            System.out.print(str.substring(i));
            System.out.println(str.substring(0,i));
        }
    }
}

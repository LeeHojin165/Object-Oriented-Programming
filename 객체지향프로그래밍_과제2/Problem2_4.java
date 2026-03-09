import java.util.Scanner;
public class Problem2_4 {
    public static void main(String args[]){
        System.out.print("소문자 알파벳 하나를 입력하시오>>");

        Scanner scanner = new Scanner(System.in);
        String s = scanner.next();
        char c = s.charAt(0);
        char im = 'a';
        for(int i=0;i<c-96;i++){
            for(int j=c-96-i;j>0;j--) {
                System.out.print(im);
                im++;
            }
            System.out.print("\n");
            im='a';
        }
        scanner.close();
    }
}

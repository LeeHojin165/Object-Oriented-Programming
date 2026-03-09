import java.util.Scanner;
public class Problem6 {
    public static void main(String args[]){
        System.out.print("1~99 사이의 정수를 입력하세요>>");
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        if(num>10 && num/10%3 != 0 && num%10%3==0) {
            System.out.print("박수짝");
        }
        else if(num<10 && num%10%3==0){
            System.out.print("박수짝");
        }
        else if(num/10%3 == 0 && num%10%3==0){
            System.out.print("박수짝짝");
        }
        scanner.close();
    }
}

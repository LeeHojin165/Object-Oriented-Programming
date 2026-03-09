import java.util.Scanner;
public class Problem12 {
    public static void main(String args[]){
        System.out.print("연산>>");
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();
        String sign = scanner.next();
        int num2 = scanner.nextInt();
        int val=0;
        switch (sign){
            case "+":
                val=num1+num2;
                break;
            case "-":
                val=num1-num2;
                break;
            case "*":
                val=num1*num2;
                break;
            case "/":
                val=num1/num2;
                break;

        }
        System.out.print(num1 + sign + num2 + "의 계산 결과는 " + val);
        scanner.close();
    }
}

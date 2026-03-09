import java.util.Scanner;
import java.util.ArrayList;
public class Problem6_2 {
    public static void main(String[] args){
        float sum=0;
        float average;
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> arr = new ArrayList<>(6);
        System.out.print("6개의 학점을 빈칸으로 분리 입력(A/B/C/D/F)>>");
        for(int i=0;i<6;i++) {
            String s = scanner.next();
            arr.add(s);
        }
        for(int i=0;i< arr.size();i++) {
            switch(arr.get(i)) {
                case "A":
                    sum+=4.0;
                    break;
                case "B":
                    sum+=3.0;
                    break;
                case "C":
                    sum+=2.0;
                    break;
                case "D":
                    sum+=1.0;
                    break;
                case "F":
                    sum+=0.0;
                    break;
            }
        }
        average = sum/arr.size();
        System.out.println(average);
        scanner.close();
    }
}

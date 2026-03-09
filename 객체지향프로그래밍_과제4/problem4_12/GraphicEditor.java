import java.util.Scanner;
public class GraphicEditor {
    public static void main(String args[]){
        Link link = new Link();
        Scanner scanner = new Scanner(System.in);
        System.out.println("그래픽 에디터 beuty을 실행합니다.");
        while(true){
            System.out.print("삽입(1), 삭제(2), 모두보기(3), 종료(4)>>");
            int num = scanner.nextInt();
            switch (num) {
                case 1:
                    System.out.print("Line(1), Rect(2), Circle(3)>>");
                    int sel = scanner.nextInt();
                    link.Insert(sel);
                    break;
                case 2:
                    System.out.print("삭제할 도형의 위치>>");
                    int loc = scanner.nextInt();
                    link.Delete(loc);
                    break;

                case 3:
                    link.printAll();
                    break;
                case 4:
                    System.out.println("beauty을 종료합니다");
                    return;
                default:
                    System.out.println("잘못된 입력입니다.");
                    break;
            }
        }
    }
}

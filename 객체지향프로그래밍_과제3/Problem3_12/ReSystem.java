import java.util.Scanner;
public class ReSystem {
    public static void main(String[] args){
        S s = new S();
        A a = new A();
        B b = new B();
        Scanner scanner = new Scanner(System.in);
        System.out.println("명품콘서트홀 예약 시스템입니다.");
        while(true){
            System.out.print("예약:1, 조회:2, 취소:3, 끝내기:4>>");
            int num =scanner.nextInt();
            if(num==1){
                System.out.print("좌석구분 S(1), A(2), B(3)>>");
                int line = scanner.nextInt();
                while(true) {
                    if (line == 1) {
                        s.show();
                        System.out.print("이름>>");
                        String name = scanner.next();
                        System.out.print("번호>>");
                        int seatnum = scanner.nextInt();
                        while(true){
                            if(seatnum>0 && seatnum<11) {
                                s.push(name, seatnum);
                                break;
                            }
                            else{
                                System.out.println("잘못된 번호입니다. 다시입력하세요");
                                System.out.print("번호>>");
                                seatnum = scanner.nextInt();
                            }
                        }
                        break;
                    } else if (line == 2) {
                        a.show();
                        System.out.print("이름>>");
                        String name = scanner.next();
                        System.out.print("번호>>");
                        int seatnum = scanner.nextInt();
                        while(true){
                            if(seatnum>0 && seatnum<11) {
                                a.push(name, seatnum);
                                break;
                            }
                            else{
                                System.out.println("잘못된 번호입니다. 다시입력하세요");
                                System.out.print("번호>>");
                                seatnum = scanner.nextInt();
                            }
                        }
                        break;
                    } else if (line == 3) {
                        b.show();
                        System.out.print("이름>>");
                        String name = scanner.next();
                        System.out.print("번호>>");
                        int seatnum = scanner.nextInt();
                        while(true){
                            if(seatnum>0 && seatnum<11) {
                                b.push(name, seatnum);
                                break;
                            }
                            else{
                                System.out.println("잘못된 번호입니다. 다시입력하세요");
                                System.out.print("번호>>");
                                seatnum = scanner.nextInt();
                            }
                        }
                        break;
                    }
                    else{
                        System.out.println("잘못된 번호입니다. 다시입력해주세요");
                        System.out.print("좌석구분 S(1), A(2), B(3)>>");
                        line = scanner.nextInt();
                        continue;
                    }
                }
            }
            else if(num==2){
                s.show();
                a.show();
                b.show();
                System.out.println("<<<조회를 완료하였습니다.>>>");
            }
            else if(num==3){
                System.out.print("좌석 S:1 A:2 B:3>>");
                int line = scanner.nextInt();
                while(true) {
                    if(line==1) {
                        s.show();
                        System.out.print("이름>>");
                        String name = scanner.next();
                        while(s.del(name)){
                            System.out.println("없는이름입니다. 다시 입력해주세요");
                            System.out.print("이름>>");
                            name = scanner.next();
                        }
                        break;
                   }
                    else if(line==2) {
                        a.show();
                        System.out.print("이름>>");
                        String name = scanner.next();
                        while(a.del(name)){
                            System.out.println("없는이름입니다. 다시 입력해주세요");
                            System.out.print("이름>>");
                            name = scanner.next();
                        }
                        break;
                    }
                    else if(line==3) {
                        b.show();
                        System.out.print("이름>>");
                        String name = scanner.next();
                        while(b.del(name)){
                            System.out.println("없는이름입니다. 다시 입력해주세요");
                            System.out.print("이름>>");
                            name = scanner.next();
                        }
                        break;
                    }
                    else{
                        System.out.println("잘못된 번호입니다. 다시입력해주세요");
                        System.out.print("좌석 S:1 A:2 B:3>>");
                        line = scanner.nextInt();
                        continue;
                    }
                }
            }
            else if(num==4) break;
            else{
                System.out.println("잘못된 번호 입니다. 다시 입력해주세요");
                continue;
            }
        }
    }
}

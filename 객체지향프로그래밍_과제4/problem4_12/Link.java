public class Link {
    private Shape head;
    private Shape tail;

    public Link(){
        this.head = null;
        this.tail = null;
    }
    public void Insert(int num){
        Shape obj = null;
        switch (num){
            case 1:
                obj = new Line();
                break;
            case 2:
                obj = new Rect();
                break;
            case 3:
                obj = new Circle();
                break;
        }
        if(head == null){
            head = obj;
            tail = obj;
        }
        else{
            tail.setNext(obj);
            tail=obj;
        }
    }
    public void Delete(int num) {
        Shape objHead = head;
        Shape objTail = tail;
        Shape objReverse = head;

        try {
            if (objHead == null) {
                System.out.println("삭제할수 없습니다");
                return;
            }

            if (num < 1) {
                System.out.println("잘못된 값을 입력하셨습니다.");
                return;
            } else if (num == 1) {
                if (head == tail) {
                    objHead = null;
                    objTail = null;
                } else {
                    head = head.getNext();
                    return;
                }
            }
            if (num > 1) {
                if (objHead != null) {
                    for (int i = 1; i < num; i++) {
                        objReverse = objHead;
                        objHead = objHead.getNext();
                    }
                }
                if (objHead == objTail) {
                    tail = objReverse;
                    tail.setNext(null);
                } else {
                    objReverse.setNext(objHead.getNext());
                }
            }
        }catch (NullPointerException e){
            System.out.println("삭제할 수 없습니다.");
        }
    }
    public void printAll(){
        Shape obj = head;
        while(obj != null){
            obj.draw();
            obj = obj.getNext();
        }
    }
}

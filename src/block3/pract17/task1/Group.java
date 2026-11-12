package block3.pract17.task1;

public class Group {
    private Student head;

    public Group() {
        head=null;
    }

    public boolean isEmpty() {
        return head==null;
    }

    private Student find(int number) {
        if (number<1) {
            return null;
        }
        Student cur=head;
        int i=1;
        while (cur!=null && i<number) {
            cur=cur.next;
            i++;
        }
        return cur;
    }

    public void add(Student s) {
        s.next=null;
        if (isEmpty()) {
            head=s;
            return;
        }
        Student cur=head;
        while (cur.next!=null) {
            cur=cur.next;
        }
        cur.next=s;
    }

    public boolean remove(int number) {
        if (isEmpty() || number<1) {
            return false;
        }
        if (number==1) {
            head=head.next;
            return true;
        }
        Student prev=find(number-1);
        if (prev==null || prev.next==null) {
            return false;
        }
        prev.next=prev.next.next;
        return true;
    }

    public void printElement(int number) {
        Student s=find(number);
        if (s==null) {
            System.out.println("Нет студента с таким номером");
        }
        else {
            s.print();
        }
    }

    public void printAll() {
        if (isEmpty()) {
            System.out.println("Список пуст");
            return;
        }
        Student cur=head;
        int i=1;
        while (cur!=null) {
            System.out.print(i+". ");
            cur.print();
            cur=cur.next;
            i++;
        }
    }

    public void clear() {
        head=null;
    }
}

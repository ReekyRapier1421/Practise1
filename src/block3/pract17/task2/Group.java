package block3.pract17.task2;

public class Group {
    private Student head;
    private Student tail;

    public Group() {
        head=null;
        tail=null;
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
        s.prev=tail;
        if (isEmpty()) {
            head=s;
        }
        else {
            tail.next=s;
        }
        tail=s;
    }

    public boolean remove(int number) {
        Student cur=find(number);
        if (cur==null) {
            return false;
        }
        if (cur.prev==null) {
            head=cur.next;
        }
        else {
            cur.prev.next=cur.next;
        }
        if (cur.next==null) {
            tail=cur.prev;
        }
        else {
            cur.next.prev=cur.prev;
        }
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
        tail=null;
    }
}

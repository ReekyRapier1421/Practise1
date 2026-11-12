package block3.pract17.task3;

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
        if (isEmpty() || number<1) {
            return null;
        }
        Student cur=head;
        for (int i=1; i<number; i++) {
            cur=cur.next;
            if (cur==head) {
                return null;
            }
        }
        return cur;
    }

    public void add(Student s) {
        if (isEmpty()) {
            head=s;
        }
        else {
            tail.next=s;
        }
        tail=s;
        tail.next=head;
    }

    public boolean remove(int number) {
        Student cur=find(number);
        if (cur==null) {
            return false;
        }
        if (head==tail) {
            head=null;
            tail=null;
            return true;
        }
        if (cur==head) {
            head=head.next;
            tail.next=head;
            return true;
        }
        Student prev=find(number-1);
        prev.next=cur.next;
        if (cur==tail) {
            tail=prev;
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
        do {
            System.out.print(i+". ");
            cur.print();
            cur=cur.next;
            i++;
        } while (cur!=head);
    }

    public void clear() {
        head=null;
        tail=null;
    }
}

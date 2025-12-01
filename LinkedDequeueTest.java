/*
 * This class contains a main function to test the LinkedDequeue class.
 * 
 * @author Daniel Kollar-Gasiewski
 */
public class LinkedDequeueTest {
    public static void main(String[] args) {
        LinkedDequeue dequeue = new LinkedDequeue();
        System.out.printf("constructor() =  %s\n", dequeue != null);

        try {
            dequeue.headAdd("First");
            dequeue.headAdd("Second");
            System.out.printf("headAdd(First)\n");
            System.out.printf("headAdd(Second)\n");
            System.out.printf("isEmpty() = %s\n", dequeue.isEmpty());
            System.out.printf("size() = %s\n", dequeue.size());
            System.out.printf("headPeek() =  %s\n", dequeue.headPeek());
            System.out.printf("headRemove() = %s\n", dequeue.headRemove());
            System.out.printf("headPeek() =  %s\n", dequeue.headPeek());
            System.out.printf("headRemove() = %s\n", dequeue.headRemove());
            System.out.printf("isEmpty() = %s\n", dequeue.isEmpty());
            System.out.printf("size() = %s\n", dequeue.size());
            System.out.printf("headPeek() should throw DequeueUnderFlowException\n");
            dequeue.headPeek();
        } catch (LinkedDequeue.DequeueUnderFlowException e) {
            System.out.println("Threw DequeueUnderFlowException");
        }

        try {
            System.out.printf("headRemove() should throw DequeueUnderFlowException\n");
            dequeue.headRemove();
        } catch (LinkedDequeue.DequeueUnderFlowException e) {
            System.out.println("Threw DequeueUnderFlowException");
        }

        try {
            dequeue.tailAdd("First");
            dequeue.tailAdd("Second");
            System.out.printf("tailAdd(First)\n");
            System.out.printf("tailAdd(Second)\n");
            System.out.printf("isEmpty() = %s\n", dequeue.isEmpty());
            System.out.printf("size() = %s\n", dequeue.size());
            System.out.printf("tailPeek() =  %s\n", dequeue.tailPeek());
            System.out.printf("tailRemove() = %s\n", dequeue.tailRemove());
            System.out.printf("tailPeek() =  %s\n", dequeue.tailPeek());
            System.out.printf("tailRemove() = %s\n", dequeue.tailRemove());
            System.out.printf("isEmpty() = %s\n", dequeue.isEmpty());
            System.out.printf("size() = %s\n", dequeue.size());
            System.out.printf("tailPeek() should throw DequeueUnderFlowException\n");
            dequeue.tailPeek();
        } catch (LinkedDequeue.DequeueUnderFlowException e) {
            System.out.println("Threw DequeueUnderFlowException");
        }

        try {
            System.out.printf("tailRemove() should throw DequeueUnderFlowException\n");
            dequeue.tailRemove();
        } catch (LinkedDequeue.DequeueUnderFlowException e) {
            System.out.println("Threw DequeueUnderFlowException");
        }

        dequeue.headAdd("Second");
        dequeue.headAdd("First");
        dequeue.tailAdd("Third");
        dequeue.tailAdd("Fourth");
        System.out.print(dequeue);
    }
}


public class PrintJobQueue {

    // Print Job Information
    static class PrintJob {
        private static int nextId = 101;

        String jobId;
        String studentName;
        String documentName;
        int pages;

        PrintJob(String studentName, String documentName, int pages) {

            if (studentName == null || studentName.trim().isEmpty()) {
                throw new IllegalArgumentException("Student name cannot be empty.");
            }

            if (documentName == null || documentName.trim().isEmpty()) {
                throw new IllegalArgumentException("Document name cannot be empty.");
            }

            if (pages <= 0) {
                throw new IllegalArgumentException("Pages must be positive.");
            }

            this.jobId = String.format("J%03d", nextId++);
            this.studentName = studentName;
            this.documentName = documentName;
            this.pages = pages;
        }

        void display() {
            System.out.println(
                    jobId + " | Student: " + studentName
                            + " | Document: " + documentName
                            + " | Pages: " + pages
            );
        }
    }

    // Circular Array Queue Implementation
    static class CircularQueue {

        private PrintJob[] queue;
        private int front;
        private int count;

        CircularQueue() {
            queue = new PrintJob[4];
            front = 0;
            count = 0;
        }

        public int size() {
            return count;
        }

        public boolean isEmpty() {
            return count == 0;
        }

        public boolean isFull() {
            return count == queue.length;
        }

        public int getCapacity() {
            return queue.length;
        }

        public int getFront() {
            return isEmpty() ? -1 : front;
        }

        public int getRear() {
            if (isEmpty()) {
                return -1;
            }

            return (front + count - 1) % queue.length;
        }

        // Expand array capacity
        public void expandCapacity() {

            PrintJob[] newQueue =
                    new PrintJob[queue.length * 2];

            for (int i = 0; i < count; i++) {
                newQueue[i] =
                        queue[(front + i) % queue.length];
            }

            queue = newQueue;
            front = 0;

            System.out.println(
                    "Capacity expanded to " + queue.length
            );
        }

        // Add a new print job
        public void enqueue(PrintJob job) {

            if (isFull()) {
                expandCapacity();
            }

            int rear = (front + count) % queue.length;

            queue[rear] = job;
            count++;

            System.out.println(job.jobId + " added successfully.");
        }

        // Remove the oldest print job
        public PrintJob dequeue() {

            if (isEmpty()) {
                System.out.println("Queue is empty. No job to remove.");
                return null;
            }

            PrintJob removedJob = queue[front];

            queue[front] = null;
            front = (front + 1) % queue.length;
            count--;

            System.out.println(
                    removedJob.jobId + " removed from the queue."
            );

            return removedJob;
        }

        // Display all waiting jobs
        public void displayAll() {

            if (isEmpty()) {
                System.out.println("No waiting print jobs.");
                return;
            }

            System.out.println("\nWaiting Print Jobs:");

            for (int i = 0; i < count; i++) {
                int index = (front + i) % queue.length;
                queue[index].display();
            }
        }
    }

    // Main Method
    public static void main(String[] args) {

        CircularQueue printQueue = new CircularQueue();

        // Seven sample jobs
        PrintJob j101 = new PrintJob(
                "Ahmed", "Assignment1.docx", 5);

        PrintJob j102 = new PrintJob(
                "Ali", "Research.pdf", 8);

        PrintJob j103 = new PrintJob(
                "Hassan", "Project.docx", 10);

        PrintJob j104 = new PrintJob(
                "Omar", "Report.pdf", 4);

        PrintJob j105 = new PrintJob(
                "Mohamed", "Notes.docx", 6);

        PrintJob j106 = new PrintJob(
                "Abdi", "Presentation.pptx", 12);

        PrintJob j107 = new PrintJob(
                "Yusuf", "FinalWork.pdf", 7);


        // STEP 1: Check new empty queue
        System.out.println("\n========== STEP 1 ==========");

        System.out.println("Size: " + printQueue.size());
        System.out.println("Empty: " + printQueue.isEmpty());

        printQueue.dequeue();


        // STEP 2: Enqueue J101 to J104
        System.out.println("\n========== STEP 2 ==========");

        printQueue.enqueue(j101);
        printQueue.enqueue(j102);
        printQueue.enqueue(j103);
        printQueue.enqueue(j104);

        System.out.println("Size: " + printQueue.size());
        System.out.println("Full: " + printQueue.isFull());
        System.out.println("Capacity: " + printQueue.getCapacity());


        // STEP 3: Dequeue twice
        System.out.println("\n========== STEP 3 ==========");

        printQueue.dequeue();
        printQueue.dequeue();

        System.out.println("Size: " + printQueue.size());


        // STEP 4: Enqueue J105 and J106
        System.out.println("\n========== STEP 4 ==========");

        printQueue.enqueue(j105);
        printQueue.enqueue(j106);

        System.out.println("Size: " + printQueue.size());
        System.out.println("Front index: " + printQueue.getFront());
        System.out.println("Rear index: " + printQueue.getRear());


        // STEP 5: Enqueue J107
        System.out.println("\n========== STEP 5 ==========");

        printQueue.enqueue(j107);

        System.out.println("Capacity: " + printQueue.getCapacity());
        System.out.println("Size: " + printQueue.size());

        printQueue.displayAll();


        // STEP 6: Display and dequeue all jobs
        System.out.println("\n========== STEP 6 ==========");

        printQueue.displayAll();

        while (!printQueue.isEmpty()) {
            printQueue.dequeue();
        }

        System.out.println("Final size: " + printQueue.size());
        System.out.println("Empty: " + printQueue.isEmpty());


        // STEP 7: Expand capacity separately
        System.out.println("\n========== STEP 7 ==========");

        int oldSize = printQueue.size();
        int oldCapacity = printQueue.getCapacity();

        printQueue.expandCapacity();

        System.out.println("Old capacity: " + oldCapacity);
        System.out.println("New capacity: " + printQueue.getCapacity());
        System.out.println("Old size: " + oldSize);
        System.out.println("New size: " + printQueue.size());
    }
}

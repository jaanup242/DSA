import java.util.Scanner;

/* ================= NODE ================= */

class TaskNode {
    int id;
    String title;
    String date;
    String time;
    String reminder;

    TaskNode next;
    TaskNode prev;

    TaskNode(int id, String title, String date, String time, String reminder) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.time = time;
        this.reminder = reminder;
        this.next = null;
        this.prev = null;
    }
}

/* ================= STACK (UNDO) ================= */

class TaskStack {
    TaskNode top;

    void push(TaskNode node) {
        TaskNode copy = new TaskNode(node.id, node.title, node.date, node.time, node.reminder);
        copy.next = top;
        top = copy;
    }

    TaskNode pop() {
        if (top == null) return null;
        TaskNode temp = top;
        top = top.next;
        return temp;
    }
}

/* ================= CIRCULAR QUEUE ================= */

class CircularQueue {
    int front = -1, rear = -1;
    int size = 5;
    String[] queue = new String[size];

    void enqueue(String reminder) {
        if ((rear + 1) % size == front) {
            System.out.println("Reminder Queue Full!");
            return;
        }

        if (front == -1) front = 0;
        rear = (rear + 1) % size;
        queue[rear] = reminder;
    }

    void dequeue() {
        if (front == -1) {
            System.out.println("No Reminders!");
            return;
        }

        System.out.println("Reminder Triggered: " + queue[front]);

        if (front == rear)
            front = rear = -1;
        else
            front = (front + 1) % size;
    }
}

/* ================= MIN HEAP ================= */

class MinHeap {
    TaskNode[] heap;
    int size;

    MinHeap(int capacity) {
        heap = new TaskNode[capacity];
        size = 0;
    }

    void insert(TaskNode task) {
        heap[size] = task;
        int i = size;
        size++;

        while (i > 0 && heap[i].date.compareTo(heap[(i - 1) / 2].date) < 0) {
            TaskNode temp = heap[i];
            heap[i] = heap[(i - 1) / 2];
            heap[(i - 1) / 2] = temp;
            i = (i - 1) / 2;
        }
    }

    TaskNode getMin() {
        if (size == 0) return null;
        return heap[0];
    }
}

/* ================= DOUBLY LINKED LIST ================= */

class TaskList {

    TaskNode head;
    TaskStack stack = new TaskStack();
    CircularQueue reminderQueue = new CircularQueue();
    MinHeap heap = new MinHeap(50);

    void addTask(int id, String title, String date, String time, String reminder) {

        TaskNode newTask = new TaskNode(id, title, date, time, reminder);

        if (head == null) {
            head = newTask;
        } else {
            TaskNode temp = head;
            while (temp.next != null)
                temp = temp.next;

            temp.next = newTask;
            newTask.prev = temp;
        }

        reminderQueue.enqueue(reminder);
        heap.insert(newTask);

        System.out.println("Task Added Successfully!");
    }

    void displayTasks() {
        TaskNode temp = head;

        if (temp == null) {
            System.out.println("No Tasks Available!");
            return;
        }

        while (temp != null) {
            System.out.println("\nID: " + temp.id);
            System.out.println("Title: " + temp.title);
            System.out.println("Date: " + temp.date);
            System.out.println("Time: " + temp.time);
            System.out.println("Reminder: " + temp.reminder);
            temp = temp.next;
        }
    }

    TaskNode linearSearch(int id) {
        TaskNode temp = head;

        while (temp != null) {
            if (temp.id == id)
                return temp;
            temp = temp.next;
        }
        return null;
    }

    void deleteTask(int id) {
        TaskNode temp = linearSearch(id);

        if (temp == null) {
            System.out.println("Task Not Found!");
            return;
        }

        stack.push(temp);

        if (temp.prev != null)
            temp.prev.next = temp.next;
        else
            head = temp.next;

        if (temp.next != null)
            temp.next.prev = temp.prev;

        System.out.println("Task Deleted Successfully!");
    }

    void undoDelete() {
        TaskNode node = stack.pop();
        if (node == null) {
            System.out.println("Nothing to Undo!");
            return;
        }

        addTask(node.id, node.title, node.date, node.time, node.reminder);
        System.out.println("Undo Successful!");
    }

    void bubbleSort() {
        if (head == null) return;

        for (TaskNode i = head; i.next != null; i = i.next) {
            for (TaskNode j = head; j.next != null; j = j.next) {

                if (j.date.compareTo(j.next.date) > 0) {

                    int tempId = j.id;
                    String tempTitle = j.title;
                    String tempDate = j.date;
                    String tempTime = j.time;
                    String tempReminder = j.reminder;

                    j.id = j.next.id;
                    j.title = j.next.title;
                    j.date = j.next.date;
                    j.time = j.next.time;
                    j.reminder = j.next.reminder;

                    j.next.id = tempId;
                    j.next.title = tempTitle;
                    j.next.date = tempDate;
                    j.next.time = tempTime;
                    j.next.reminder = tempReminder;
                }
            }
        }

        System.out.println("Tasks Sorted by Date!");
    }

    void showNextTask() {
        TaskNode t = heap.getMin();
        if (t != null)
            System.out.println("Next Upcoming Task: " + t.title + " on " + t.date);
        else
            System.out.println("No Tasks!");
    }

    void triggerReminder() {
        reminderQueue.dequeue();
    }
}

/* ================= MAIN CLASS ================= */

public class Task {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskList list = new TaskList();

        int choice;

        do {
            System.out.println("\n===== TASK TRACKER USING DSA =====");
            System.out.println("1. Add Task");
            System.out.println("2. Display Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. Undo Delete");
            System.out.println("5. Search Task");
            System.out.println("6. Sort Tasks by Date");
            System.out.println("7. Show Next Priority Task");
            System.out.println("8. Trigger Reminder");
            System.out.println("0. Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    System.out.println("Choose Time Option:");
                    System.out.println("1. Enter Time Manually");
                    System.out.println("2. Use Current System Time");
                    int timeChoice = sc.nextInt();
                    sc.nextLine();

                    String time;

                    if (timeChoice == 1) {
                        System.out.print("Enter Time (HH:MM): ");
                        time = sc.nextLine();
                    } else if (timeChoice == 2) {
                        java.time.LocalTime currentTime = java.time.LocalTime.now();
                        time = currentTime.toString();
                        System.out.println("System Time Selected: " + time);
                    } else {
                        System.out.println("Invalid Option! Setting default time.");
                        time = "00:00";
                    }

                    System.out.print("Enter Reminder: ");
                    String reminder = sc.nextLine();

                    list.addTask(id, title, date, time, reminder);
                    break;

                case 2:
                    list.displayTasks();
                    break;

                case 3:
                    System.out.print("Enter ID to Delete: ");
                    list.deleteTask(sc.nextInt());
                    break;

                case 4:
                    list.undoDelete();
                    break;
                    

                case 5:
                    System.out.print("Enter ID to Search: ");
                    TaskNode found = list.linearSearch(sc.nextInt());
                    if (found != null)
                        System.out.println("Task Found: " + found.title);
                    else
                        System.out.println("Task Not Found!");
                    break;

                case 6:
                    list.bubbleSort();
                    break;

                case 7:
                    list.showNextTask();
                    break;

                case 8:
                    list.triggerReminder();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
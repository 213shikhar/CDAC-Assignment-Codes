import java.util.*;
class Task implements Comparable<Task>{
    int id;
    String name;
    int priority;
    Task(int id, String name, int priority){
        this.id = id;
        this.name = name;
        this.priority = priority;
    }

    @Override
    public int compareTo(Task other) {
        return this.priority - other.priority;
    }

    @Override
    public String toString(){
        return "TaskId: "+ id + " Name: " + name + " Priority: "+ priority;
    }
}

class TaskScheduler{
    Queue<Task> qt;
    TaskScheduler(){
        qt = new PriorityQueue<>();
    }

    void addTask(Task t){
        qt.add(t);
    }

    Task getNextTask(){
        if(qt.isEmpty()){
            return null;
        }
        return qt.poll();
    }

    Task peekNextTask(){
        if(qt.isEmpty()){
            return null;
        }
        return qt.peek();
    }
    boolean isEmpty(){
        return qt.isEmpty();
    }
}

public class TaskSchedulerTest{
    public static void main(String[] args) {
        TaskScheduler TO = new TaskScheduler();
        // adding tasks
        TO.addTask(new Task(1, "Task 1", 4));
        TO.addTask(new Task(2, "Task 2", 2));
        TO.addTask(new Task(3, "Task 3", 5));
        TO.addTask(new Task(4, "Task 4", 1));
        TO.addTask(new Task(5, "Task 5", 3));

        // displaying 
        System.out.println("Peek");
        System.out.println(TO.peekNextTask());

        // displaying all tasks
        System.out.println("All tasks");
        while(!TO.isEmpty()){
            System.out.println(TO.getNextTask());
        }
    }
}
/* PS C:\Users\shikh\Desktop\CDAC\Java\Java Programs\Collections3> java TaskSchedulerTest      
Peek
TaskId: 4 Name: Task 4 Priority: 1
All tasks
TaskId: 4 Name: Task 4 Priority: 1
TaskId: 2 Name: Task 2 Priority: 2
TaskId: 5 Name: Task 5 Priority: 3
TaskId: 1 Name: Task 1 Priority: 4
TaskId: 3 Name: Task 3 Priority: 5*/
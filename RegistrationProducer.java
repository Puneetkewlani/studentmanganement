import java.util.concurrent.BlockingQueue;
public class RegistrationProducer implements Runnable {
    BlockingQueue<Student> queue;
    public static final Student POISON = new Student("","","",0,"");
    public RegistrationProducer(BlockingQueue<Student> queue) { this.queue=queue; }
    public void run() {
        Student[] students={new Student("Rahul","rahul@gmail.com","CSE",85,"Delhi"),new Student("Priya","priya@gmail.com","CSE",91,"Chandigarh"),new Student("Aman","aman@gmail.com","ECE",35,"Panchkula"),new Student("Riya","riya@gmail.com","CSE",78,"Mohali"),new Student("Karan","karan@gmail.com","IT",65,"Ludhiana")};
        try {
            for(Student s:students) { queue.put(s); System.out.println("Producer: Created registration request for "+s.name); }
            queue.put(POISON); queue.put(POISON);
        } catch(InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

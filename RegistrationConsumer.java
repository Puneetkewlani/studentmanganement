import java.sql.*;
import java.util.concurrent.BlockingQueue;
public class RegistrationConsumer implements Runnable {
    BlockingQueue<Student> queue; StudentDAO dao; StudentCounter counter;
    public RegistrationConsumer(BlockingQueue<Student> queue,StudentDAO dao,StudentCounter counter) { this.queue=queue; this.dao=dao; this.counter=counter; }
    public void run() {
        String thread=Thread.currentThread().getName();
        try {
            while(true) {
                Student s=queue.take();
                if(s==RegistrationProducer.POISON) break;
                System.out.println(thread+": Processing "+s.name);
                try(Connection con=DBConnection.getConnection()) {
                    boolean success=dao.insertStudent(con,s);
                    if(success) counter.increment();
                    System.out.println(thread+": "+s.name+(success?" registered successfully":" registration failed"));
                } catch(SQLException e) { System.out.println(thread+": "+e.getMessage()); }
            }
        } catch(InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

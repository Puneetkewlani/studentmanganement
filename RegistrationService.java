import java.util.concurrent.*;
public class RegistrationService {
    StudentDAO dao; StudentCounter counter;
    public RegistrationService(StudentDAO dao,StudentCounter counter) { this.dao=dao; this.counter=counter; }
    public void concurrentRegistration() {
        ExecutorService executor=Executors.newFixedThreadPool(5);
        Student[] students={new Student("Arjun","arjun@gmail.com","CSE",88,"Delhi"),new Student("Neha","neha@gmail.com","IT",76,"Mohali"),new Student("Rohit","rohit@gmail.com","ECE",38,"Ambala"),new Student("Simran","simran@gmail.com","CSE",94,"Chandigarh"),new Student("Vikram","vikram@gmail.com","IT",69,"Panchkula")};
        for(Student s:students) executor.execute(new StudentRegistrationTask(s,dao,counter));
        stopExecutor(executor);
        System.out.println("Total successful registrations: "+counter.getCount());
    }
    public void generateReports() {
        ExecutorService executor=Executors.newFixedThreadPool(3);
        for(int i=1;i<=3;i++) executor.execute(new StudentReportTask(dao,i));
        stopExecutor(executor);
    }
    public void producerConsumer() {
        BlockingQueue<Student> queue=new ArrayBlockingQueue<>(5);
        Thread producer=new Thread(new RegistrationProducer(queue),"Producer");
        Thread consumer1=new Thread(new RegistrationConsumer(queue,dao,counter),"Consumer-1");
        Thread consumer2=new Thread(new RegistrationConsumer(queue,dao,counter),"Consumer-2");
        producer.start(); consumer1.start(); consumer2.start();
        try {
            producer.join(); consumer1.join(); consumer2.join();
            System.out.println("All registration requests processed!");
            System.out.println("Total successful registrations: "+counter.getCount());
        } catch(InterruptedException e) { producer.interrupt(); consumer1.interrupt(); consumer2.interrupt(); Thread.currentThread().interrupt(); }
    }
    private void stopExecutor(ExecutorService executor) {
        executor.shutdown();
        try { if(!executor.awaitTermination(1,TimeUnit.MINUTES)) { executor.shutdownNow(); if(!executor.awaitTermination(1,TimeUnit.MINUTES)) System.out.println("Executor did not terminate"); } }
        catch(InterruptedException e) { executor.shutdownNow(); Thread.currentThread().interrupt(); }
    }
}

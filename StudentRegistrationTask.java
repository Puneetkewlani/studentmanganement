public class StudentRegistrationTask implements Runnable {
    Student student; StudentDAO dao; StudentCounter counter;
    public StudentRegistrationTask(Student student, StudentDAO dao, StudentCounter counter) {
        this.student=student; this.dao=dao; this.counter=counter;
    }
    public void run() {
        boolean success=dao.addStudent(student);
        if(success) counter.increment();
        System.out.println(Thread.currentThread().getName()+": "+student.name+(success?" registered successfully":" registration failed"));
    }
}

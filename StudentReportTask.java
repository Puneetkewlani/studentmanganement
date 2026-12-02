public class StudentReportTask implements Runnable {
    StudentDAO dao; int type;
    public StudentReportTask(StudentDAO dao,int type) { this.dao=dao; this.type=type; }
    public void run() {
        System.out.println(Thread.currentThread().getName()+" generating report");
        switch(type) {
            case 1: System.out.println("Students above 75:"); dao.above75(); break;
            case 2: System.out.println("Students below 40:"); dao.below40(); break;
            case 3: dao.averageMarks(); break;
        }
    }
}

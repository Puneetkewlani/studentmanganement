import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        StudentDAO dao=new StudentDAO();
        StudentCounter counter=new StudentCounter();
        RegistrationService service=new RegistrationService(dao,counter);
        int choice;
        do {
            System.out.println("\nStudent Management System\n1. Add Student\n2. Display All Students\n3. Search Student by ID\n4. Update Student Marks\n5. Delete Student\n6. Search Students by Course\n7. Students Above 75\n8. Concurrent Registration\n9. Concurrent Reports\n10. Producer Consumer\n11. Registration Counter\n0. Exit");
            System.out.print("Enter choice: ");
            choice=sc.nextInt(); sc.nextLine();
            switch(choice) {
                case 1:
                    System.out.print("Enter name: "); String name=sc.nextLine();
                    System.out.print("Enter email: "); String email=sc.nextLine();
                    System.out.print("Enter course: "); String course=sc.nextLine();
                    System.out.print("Enter marks: "); double marks=sc.nextDouble(); sc.nextLine();
                    System.out.print("Enter city: "); String city=sc.nextLine();
                    if(dao.addStudent(new Student(name,email,course,marks,city))) { counter.increment(); System.out.println("Student added"); }
                    else System.out.println("Registration failed");
                    break;
                case 2: dao.displayAll(); break;
                case 3: System.out.print("Enter student ID: "); dao.searchById(sc.nextInt()); break;
                case 4: System.out.print("Enter student ID: "); int id=sc.nextInt(); System.out.print("Enter new marks: "); dao.updateMarks(id,sc.nextDouble()); break;
                case 5: System.out.print("Enter student ID: "); dao.deleteStudent(sc.nextInt()); break;
                case 6: System.out.print("Enter course: "); dao.searchByCourse(sc.nextLine()); break;
                case 7: dao.above75(); break;
                case 8: service.concurrentRegistration(); break;
                case 9: service.generateReports(); break;
                case 10: service.producerConsumer(); break;
                case 11: System.out.println("Successful registrations: "+counter.getCount()); break;
                case 0: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice");
            }
        } while(choice!=0);
        sc.close();
    }
}

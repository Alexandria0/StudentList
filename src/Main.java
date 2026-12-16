
//facem aici prin switch()

public class Main{
    public static void main(String[] args){

        Student student1 = new Student(1, "Alex", 20, 9.5);
        Student student2 = new Student(2, "Maria", 19, 10);
        System.out.println(student1);
        System.out.println(student2);

        StudentManager manager = new StudentManager();
        manager.addStudent(student1);
        manager.displayStudents();
        Student result = manager.findStudentById(1);
        System.out.println(result);
//        boolean rez = manager.removeStudent(1);
//        if(rez){
//            System.out.println("Studentul a fost sters");
//        } else {
//            System.out.println("Studentul nu exista");
//        }
        int cnt = manager.getStudentCount();
        System.out.println(cnt);
    }
}